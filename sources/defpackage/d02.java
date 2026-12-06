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
public abstract class d02 extends fw3 {
    public fc1 f2;
    public final ChatActivityEnterView g2;

    public d02(ChatActivityEnterView chatActivityEnterView, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.g2 = chatActivityEnterView;
    }

    @Override
    public final void F() {
        e02 e02Var = this.g2.O3;
        if (e02Var != null) {
            e02Var.G1();
        }
    }

    @Override
    public final void G() {
        e02 e02Var = this.g2.O3;
        if (e02Var != null) {
            e02Var.d();
        }
    }

    public final void K(Uri uri, String str) {
        boolean z;
        gw1 gw1Var = this.g2.E3;
        if (gw1Var != null && gw1Var.z()) {
            z = true;
        } else {
            z = false;
        }
        Utilities.e.b(new to1(this, uri, ul.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), z), (byte) 12));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        gw1 gw1Var = chatActivityEnterView.E3;
        if (gw1Var != null && gw1Var.getParentActivity() != null) {
            ct6 ct6Var = (ct6) arrayList.get(0);
            if (chatActivityEnterView.o3) {
                ul.v1(this);
                ul.f3(new b02(this, arrayList, file, (byte) 0), 100L);
                return;
            }
            PhotoViewer.r0().T1(null, gw1Var, chatActivityEnterView.K4);
            PhotoViewer.r0().o1(arrayList, 0, 2, false, new c02(this, ct6Var, file), chatActivityEnterView.E3);
        }
    }

    public final void M(kt4 kt4Var, boolean z, int i, int i2) {
        k97 threadMessage;
        k97 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        gw1 gw1Var = chatActivityEnterView.E3;
        kb7 kb7Var = chatActivityEnterView.M0;
        gca gcaVar = null;
        if (kb7Var != null) {
            kb7Var.f(true);
            chatActivityEnterView.M0 = null;
        }
        vv1 vv1Var = chatActivityEnterView.K3;
        if (vv1Var != null && gw1Var != null && vv1Var.f) {
            gw1Var.vc();
            return;
        }
        ru5 ru5Var = (ru5) kt4Var.b;
        boolean hasMimeType = ru5Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.S;
        if (hasMimeType) {
            Uri e = ru5Var.e();
            long j = chatActivityEnterView.F3;
            k97 k97Var = chatActivityEnterView.I3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            vv1 vv1Var2 = chatActivityEnterView.K3;
            if (gw1Var != null) {
                gcaVar = gw1Var.X6();
            }
            vea.S(k5Var, null, null, e, null, "image/gif", j, k97Var, threadMessage2, null, vv1Var2, z, kt4Var, gcaVar);
        } else {
            Uri e2 = ru5Var.e();
            long j2 = chatActivityEnterView.F3;
            k97 k97Var2 = chatActivityEnterView.I3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            if (gw1Var != null) {
                gcaVar = gw1Var.X6();
            }
            vea.X(k5Var, e2, j2, k97Var2, threadMessage, kt4Var, null, z, 0, gcaVar);
        }
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.v(null, true, i, i2, 0L);
        }
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d02.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override
    public final nvb getResourcesProvider() {
        return this.g2.K4;
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        gw1 gw1Var = chatActivityEnterView.E3;
        if (gw1Var != null) {
            gw1Var.extendActionMode(menu);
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
                cx3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            } else {
                cx3.b(editorInfo, null);
            }
            return jye.a(onCreateInputConnection, editorInfo, new gf1(this, (byte) 13));
        } catch (Throwable th) {
            if4.g(th, true);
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
        e02 e02Var = this.g2.O3;
        if (e02Var != null) {
            e02Var.C();
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        sy5 sy5Var;
        az1 az1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.g2;
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.s();
        }
        ay1 ay1Var = chatActivityEnterView.R0;
        if (ay1Var != null) {
            if (chatActivityEnterView.E3 != null && (az1Var = chatActivityEnterView.F0) != null && az1Var.getSelectionEnd() != chatActivityEnterView.F0.getSelectionStart()) {
                z = true;
            } else {
                z = false;
            }
            if (ay1Var.x != z) {
                ay1Var.x = z;
                ay1Var.invalidate();
            }
            if (!z && (sy5Var = chatActivityEnterView.w7) != null) {
                sy5Var.v();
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
                fc1 fc1Var = this.f2;
                if (fc1Var == null) {
                    fc1Var = new fc1(this);
                    this.f2 = fc1Var;
                    fc1Var.h = new Runnable(this) {
                        public final d02 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            d02 d02Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = d02Var.g2;
                                    int i2 = ChatActivityEnterView.W7;
                                    chatActivityEnterView2.i2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = d02Var.g2;
                                    chatActivityEnterView3.a4 = false;
                                    chatActivityEnterView3.o1();
                                    return;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = ul.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                fc1Var.i = false;
                fc1Var.c = 0;
                fc1Var.a(rectF);
                return this.f2.b(motionEvent);
            } else if (chatActivityEnterView.T0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Y1(0, false);
                    chatActivityEnterView.V0.s(false);
                    requestFocus();
                }
                if (ul.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                chatActivityEnterView.h2(i, 0, true, true);
                if (chatActivityEnterView.o4) {
                    chatActivityEnterView.Z1(false, true, false, true);
                    chatActivityEnterView.a4 = true;
                    ul.f3(new Runnable(this) {
                        public final d02 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            d02 d02Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = d02Var.g2;
                                    int i2 = ChatActivityEnterView.W7;
                                    chatActivityEnterView2.i2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = d02Var.g2;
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
                    if4.g(e, true);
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
        rect.bottom = ul.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        kua kuaVar = this.g2.b2;
        if (kuaVar.getForeground() != null) {
            kuaVar.invalidateDrawable(kuaVar.getForeground());
        }
    }
}
