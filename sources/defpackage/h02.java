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
public abstract class h02 extends jw3 {
    public kc1 f2;
    public final ChatActivityEnterView g2;

    public h02(ChatActivityEnterView chatActivityEnterView, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.g2 = chatActivityEnterView;
    }

    @Override
    public final void F() {
        i02 i02Var = this.g2.O3;
        if (i02Var != null) {
            i02Var.D1();
        }
    }

    @Override
    public final void G() {
        i02 i02Var = this.g2.O3;
        if (i02Var != null) {
            i02Var.d();
        }
    }

    public final void K(Uri uri, String str) {
        boolean z;
        kw1 kw1Var = this.g2.E3;
        if (kw1Var != null && kw1Var.z()) {
            z = true;
        } else {
            z = false;
        }
        Utilities.e.b(new yo1(this, uri, bm.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), z), (byte) 12));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        kw1 kw1Var = chatActivityEnterView.E3;
        if (kw1Var != null && kw1Var.getParentActivity() != null) {
            hu6 hu6Var = (hu6) arrayList.get(0);
            if (chatActivityEnterView.o3) {
                bm.w1(this);
                bm.g3(new f02(this, arrayList, file, (byte) 0), 100L);
                return;
            }
            PhotoViewer.r0().T1(null, kw1Var, chatActivityEnterView.K4);
            PhotoViewer.r0().o1(arrayList, 0, 2, false, new g02(this, hu6Var, file), chatActivityEnterView.E3);
        }
    }

    public final void M(wr3 wr3Var, boolean z, int i, int i2) {
        pa7 threadMessage;
        pa7 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        kw1 kw1Var = chatActivityEnterView.E3;
        pc7 pc7Var = chatActivityEnterView.M0;
        ada adaVar = null;
        if (pc7Var != null) {
            pc7Var.f(true);
            chatActivityEnterView.M0 = null;
        }
        zv1 zv1Var = chatActivityEnterView.K3;
        if (zv1Var != null && kw1Var != null && zv1Var.f) {
            kw1Var.vc();
            return;
        }
        vv5 vv5Var = (vv5) wr3Var.b;
        boolean hasMimeType = vv5Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.S;
        if (hasMimeType) {
            Uri e = vv5Var.e();
            long j = chatActivityEnterView.F3;
            pa7 pa7Var = chatActivityEnterView.I3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            zv1 zv1Var2 = chatActivityEnterView.K3;
            if (kw1Var != null) {
                adaVar = kw1Var.X6();
            }
            qfa.S(k5Var, null, null, e, null, "image/gif", j, pa7Var, threadMessage2, null, zv1Var2, z, wr3Var, adaVar);
        } else {
            Uri e2 = vv5Var.e();
            long j2 = chatActivityEnterView.F3;
            pa7 pa7Var2 = chatActivityEnterView.I3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            if (kw1Var != null) {
                adaVar = kw1Var.X6();
            }
            qfa.X(k5Var, e2, j2, pa7Var2, threadMessage, wr3Var, null, z, 0, adaVar);
        }
        i02 i02Var = chatActivityEnterView.O3;
        if (i02Var != null) {
            i02Var.v(null, true, i, i2, 0L);
        }
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h02.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override
    public final iwb getResourcesProvider() {
        return this.g2.K4;
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        kw1 kw1Var = chatActivityEnterView.E3;
        if (kw1Var != null) {
            kw1Var.extendActionMode(menu);
        } else {
            chatActivityEnterView.E0(menu);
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
            int i = ChatActivityEnterView.W7;
            if (chatActivityEnterView.Q2 != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !chatActivityEnterView.S7) {
                gx3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            } else {
                gx3.b(editorInfo, null);
            }
            return eze.a(onCreateInputConnection, editorInfo, new cf1(this, (byte) 14));
        } catch (Throwable th) {
            mf4.g(th, true);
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
            chatActivityEnterView.c2(z2);
            if (chatActivityEnterView.U <= 2 || TextUtils.isEmpty(getText().toString().trim())) {
                z3 = false;
            }
            chatActivityEnterView.j2(z3);
        }
        chatActivityEnterView.T = false;
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        i02 i02Var = this.g2.O3;
        if (i02Var != null) {
            i02Var.H();
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        wz5 wz5Var;
        ez1 ez1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.g2;
        i02 i02Var = chatActivityEnterView.O3;
        if (i02Var != null) {
            i02Var.s();
        }
        fy1 fy1Var = chatActivityEnterView.R0;
        if (fy1Var != null) {
            if (chatActivityEnterView.E3 != null && (ez1Var = chatActivityEnterView.F0) != null && ez1Var.getSelectionEnd() != chatActivityEnterView.F0.getSelectionStart()) {
                z = true;
            } else {
                z = false;
            }
            if (fy1Var.x != z) {
                fy1Var.x = z;
                fy1Var.invalidate();
            }
            if (!z && (wz5Var = chatActivityEnterView.w7) != null) {
                wz5Var.v();
                chatActivityEnterView.w7 = null;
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
                K(primaryClip.getItemAt(0).getUri(), primaryClip.getDescription().getMimeType(0));
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        if (!chatActivityEnterView.t4 && chatActivityEnterView.q4 == null) {
            if (!chatActivityEnterView.A0 && !chatActivityEnterView.S0()) {
                kc1 kc1Var = this.f2;
                if (kc1Var == null) {
                    kc1Var = new kc1(this);
                    this.f2 = kc1Var;
                    kc1Var.h = new Runnable(this) {
                        public final h02 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            h02 h02Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = h02Var.g2;
                                    int i2 = ChatActivityEnterView.W7;
                                    chatActivityEnterView2.i2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = h02Var.g2;
                                    chatActivityEnterView3.a4 = false;
                                    chatActivityEnterView3.o1();
                                    return;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                kc1Var.i = false;
                kc1Var.c = 0;
                kc1Var.a(rectF);
                return this.f2.b(motionEvent);
            } else if (chatActivityEnterView.T0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Y1(0, false);
                    chatActivityEnterView.V0.r(false);
                    requestFocus();
                }
                if (bm.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                chatActivityEnterView.h2(i, 0, true, true);
                if (chatActivityEnterView.o4) {
                    chatActivityEnterView.Z1(false, true, false, true);
                    chatActivityEnterView.a4 = true;
                    bm.g3(new Runnable(this) {
                        public final h02 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            h02 h02Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = h02Var.g2;
                                    int i2 = ChatActivityEnterView.W7;
                                    chatActivityEnterView2.i2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = h02Var.g2;
                                    chatActivityEnterView3.a4 = false;
                                    chatActivityEnterView3.o1();
                                    return;
                            }
                        }
                    }, 200L);
                    return true;
                }
                chatActivityEnterView.o1();
                return true;
            } else {
                try {
                    return super.onTouchEvent(motionEvent);
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        if (!chatActivityEnterView.A0 && !chatActivityEnterView.S0()) {
            return false;
        }
        return super.requestFocus(i, rect);
    }

    @Override
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = bm.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        hva hvaVar = this.g2.b2;
        if (hvaVar.getForeground() != null) {
            hvaVar.invalidateDrawable(hvaVar.getForeground());
        }
    }
}
