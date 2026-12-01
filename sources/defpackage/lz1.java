package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.PhotoViewer;
public abstract class lz1 extends fv3 {
    public nb1 f2;
    public final ChatActivityEnterView g2;

    public lz1(ChatActivityEnterView chatActivityEnterView, Context context, atb atbVar) {
        super(context, atbVar);
        this.g2 = chatActivityEnterView;
    }

    @Override
    public final void E() {
        mz1 mz1Var = this.g2.O3;
        if (mz1Var != null) {
            mz1Var.s1();
        }
    }

    @Override
    public final void F() {
        mz1 mz1Var = this.g2.O3;
        if (mz1Var != null) {
            mz1Var.e();
        }
    }

    public final void J(Uri uri, String str) {
        boolean z;
        ov1 ov1Var = this.g2.E3;
        if (ov1Var != null && ov1Var.y()) {
            z = true;
        } else {
            z = false;
        }
        Utilities.e.c(new co1(this, uri, gl.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), z), (byte) 12));
    }

    public final void K(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        ov1 ov1Var = chatActivityEnterView.E3;
        if (ov1Var != null && ov1Var.getParentActivity() != null) {
            rr6 rr6Var = (rr6) arrayList.get(0);
            if (chatActivityEnterView.o3) {
                gl.u1(this);
                gl.e3(new jz1(this, arrayList, file, (byte) 0), 100L);
                return;
            }
            PhotoViewer.r0().T1(null, ov1Var, chatActivityEnterView.K4);
            PhotoViewer.r0().o1(arrayList, 0, 2, false, new kz1(this, rr6Var, file), chatActivityEnterView.E3);
        }
    }

    public final void L(th4 th4Var, boolean z, int i, int i2) {
        z77 threadMessage;
        z77 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        ov1 ov1Var = chatActivityEnterView.E3;
        z97 z97Var = chatActivityEnterView.M0;
        y9a y9aVar = null;
        if (z97Var != null) {
            z97Var.f(true);
            chatActivityEnterView.M0 = null;
        }
        dv1 dv1Var = chatActivityEnterView.K3;
        if (dv1Var != null && ov1Var != null && dv1Var.f) {
            ov1Var.tc();
            return;
        }
        ht5 ht5Var = (ht5) th4Var.b;
        boolean hasMimeType = ht5Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.S;
        if (hasMimeType) {
            Uri f = ht5Var.f();
            long j = chatActivityEnterView.F3;
            z77 z77Var = chatActivityEnterView.I3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            dv1 dv1Var2 = chatActivityEnterView.K3;
            if (ov1Var != null) {
                y9aVar = ov1Var.X6();
            }
            oca.S(k5Var, null, null, f, null, "image/gif", j, z77Var, threadMessage2, null, dv1Var2, z, th4Var, y9aVar);
        } else {
            Uri f2 = ht5Var.f();
            long j2 = chatActivityEnterView.F3;
            z77 z77Var2 = chatActivityEnterView.I3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            if (ov1Var != null) {
                y9aVar = ov1Var.X6();
            }
            oca.X(k5Var, f2, j2, z77Var2, threadMessage, th4Var, null, z, 0, y9aVar);
        }
        mz1 mz1Var = chatActivityEnterView.O3;
        if (mz1Var != null) {
            mz1Var.w(null, true, i, i2, 0L);
        }
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz1.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override
    public final atb getResourcesProvider() {
        return this.g2.K4;
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        ov1 ov1Var = chatActivityEnterView.E3;
        if (ov1Var != null) {
            ov1Var.extendActionMode(menu);
        } else {
            chatActivityEnterView.F0(menu);
        }
    }

    @Override
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection == null) {
            return null;
        }
        try {
            int i = ChatActivityEnterView.X7;
            if (chatActivityEnterView.Q2 != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !chatActivityEnterView.T7) {
                cw3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            } else {
                cw3.b(editorInfo, null);
            }
            return rve.a(onCreateInputConnection, editorInfo, new fe1(this, (byte) 14));
        } catch (Throwable th) {
            zd4.g(th, true);
            return onCreateInputConnection;
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (getMeasuredWidth() == 0 && getMeasuredHeight() == 0) {
            z = true;
        } else {
            z = false;
        }
        ChatActivityEnterView chatActivityEnterView = this.g2;
        chatActivityEnterView.T = z;
        super.onMeasure(i, i2);
        if (chatActivityEnterView.T) {
            int lineCount = getLineCount();
            chatActivityEnterView.U = lineCount;
            if (lineCount > 2 && !TextUtils.isEmpty(getText().toString().trim())) {
                z2 = true;
            } else {
                z2 = false;
            }
            chatActivityEnterView.e2(z2);
            if (chatActivityEnterView.U <= 2 || TextUtils.isEmpty(getText().toString().trim())) {
                z3 = false;
            }
            chatActivityEnterView.l2(z3);
        }
        chatActivityEnterView.T = false;
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        mz1 mz1Var = this.g2.O3;
        if (mz1Var != null) {
            mz1Var.I();
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        hx5 hx5Var;
        iy1 iy1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.g2;
        mz1 mz1Var = chatActivityEnterView.O3;
        if (mz1Var != null) {
            mz1Var.v();
        }
        ix1 ix1Var = chatActivityEnterView.R0;
        if (ix1Var != null) {
            if (chatActivityEnterView.E3 != null && (iy1Var = chatActivityEnterView.F0) != null && iy1Var.getSelectionEnd() != chatActivityEnterView.F0.getSelectionStart()) {
                z = true;
            } else {
                z = false;
            }
            if (ix1Var.x != z) {
                ix1Var.x = z;
                ix1Var.invalidate();
            }
            if (!z && (hx5Var = chatActivityEnterView.x7) != null) {
                hx5Var.v();
                chatActivityEnterView.x7 = null;
            }
        }
    }

    @Override
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ChatActivityEnterView chatActivityEnterView = this.g2;
            chatActivityEnterView.M2 = true;
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("image/*") && chatActivityEnterView.Q2 == null) {
                J(primaryClip.getItemAt(0).getUri(), primaryClip.getDescription().getMimeType(0));
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        if (!chatActivityEnterView.t4 && chatActivityEnterView.q4 == null) {
            if (!chatActivityEnterView.A0 && !chatActivityEnterView.T0()) {
                nb1 nb1Var = this.f2;
                if (nb1Var == null) {
                    nb1Var = new nb1(this);
                    this.f2 = nb1Var;
                    nb1Var.h = new Runnable(this) {
                        public final lz1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            lz1 lz1Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = lz1Var.g2;
                                    int i2 = ChatActivityEnterView.X7;
                                    chatActivityEnterView2.k2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = lz1Var.g2;
                                    chatActivityEnterView3.a4 = false;
                                    chatActivityEnterView3.p1();
                                    return;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                nb1Var.i = false;
                nb1Var.c = 0;
                nb1Var.a(rectF);
                return this.f2.b(motionEvent);
            } else if (chatActivityEnterView.U0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Z1(0, false);
                    chatActivityEnterView.V0.r(false);
                    requestFocus();
                }
                if (gl.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                chatActivityEnterView.j2(i, 0, true, true);
                if (chatActivityEnterView.o4) {
                    chatActivityEnterView.b2(false, true, false, true);
                    chatActivityEnterView.a4 = true;
                    gl.e3(new Runnable(this) {
                        public final lz1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            lz1 lz1Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = lz1Var.g2;
                                    int i2 = ChatActivityEnterView.X7;
                                    chatActivityEnterView2.k2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = lz1Var.g2;
                                    chatActivityEnterView3.a4 = false;
                                    chatActivityEnterView3.p1();
                                    return;
                            }
                        }
                    }, 200L);
                    return true;
                }
                chatActivityEnterView.p1();
                return true;
            } else {
                try {
                    return super.onTouchEvent(motionEvent);
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        if (!chatActivityEnterView.A0 && !chatActivityEnterView.T0()) {
            return false;
        }
        return super.requestFocus(i, rect);
    }

    @Override
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = gl.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        wra wraVar = this.g2.b2;
        if (wraVar.getForeground() != null) {
            wraVar.invalidateDrawable(wraVar.getForeground());
        }
    }
}
