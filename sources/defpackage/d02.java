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
public abstract class d02 extends yw3 {
    public nc1 f2;
    public final ChatActivityEnterView g2;

    public d02(ChatActivityEnterView chatActivityEnterView, Context context, ayb aybVar) {
        super(context, aybVar);
        this.g2 = chatActivityEnterView;
    }

    @Override
    public final void F() {
        e02 e02Var = this.g2.O3;
        if (e02Var != null) {
            e02Var.i1();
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
        Utilities.e.b(new ip1(this, uri, bm.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), z), (byte) 9));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        gw1 gw1Var = chatActivityEnterView.E3;
        if (gw1Var != null && gw1Var.getParentActivity() != null) {
            uu6 uu6Var = (uu6) arrayList.get(0);
            if (chatActivityEnterView.o3) {
                bm.w1(this);
                bm.g3(new b02(this, arrayList, file, (byte) 0), 100L);
                return;
            }
            PhotoViewer.r0().T1(null, gw1Var, chatActivityEnterView.K4);
            PhotoViewer.r0().o1(arrayList, 0, 2, false, new c02(this, uu6Var, file), chatActivityEnterView.E3);
        }
    }

    public final void M(xl4 xl4Var, boolean z, int i, int i2) {
        bb7 threadMessage;
        bb7 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        gw1 gw1Var = chatActivityEnterView.E3;
        cd7 cd7Var = chatActivityEnterView.M0;
        bea beaVar = null;
        if (cd7Var != null) {
            cd7Var.f(true);
            chatActivityEnterView.M0 = null;
        }
        vv1 vv1Var = chatActivityEnterView.K3;
        if (vv1Var != null && gw1Var != null && vv1Var.f) {
            gw1Var.tc();
            return;
        }
        sw5 sw5Var = (sw5) xl4Var.b;
        boolean hasMimeType = sw5Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.S;
        if (hasMimeType) {
            Uri e = sw5Var.e();
            long j = chatActivityEnterView.F3;
            bb7 bb7Var = chatActivityEnterView.I3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            vv1 vv1Var2 = chatActivityEnterView.K3;
            if (gw1Var != null) {
                beaVar = gw1Var.W6();
            }
            rga.S(k5Var, null, null, e, null, "image/gif", j, bb7Var, threadMessage2, null, vv1Var2, z, xl4Var, beaVar);
        } else {
            Uri e2 = sw5Var.e();
            long j2 = chatActivityEnterView.F3;
            bb7 bb7Var2 = chatActivityEnterView.I3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            if (gw1Var != null) {
                beaVar = gw1Var.W6();
            }
            rga.X(k5Var, e2, j2, bb7Var2, threadMessage, xl4Var, null, z, 0, beaVar);
        }
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.p(null, true, i, i2, 0L);
        }
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d02.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override
    public final ayb getResourcesProvider() {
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
            int i = ChatActivityEnterView.U7;
            if (chatActivityEnterView.Q2 != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !chatActivityEnterView.Q7) {
                vx3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            } else {
                vx3.b(editorInfo, null);
            }
            return b1f.a(onCreateInputConnection, editorInfo, new ff1(this, (byte) 13));
        } catch (Throwable th) {
            cg4.g(th, true);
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
            e02Var.z();
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        t06 t06Var;
        az1 az1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.g2;
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.o();
        }
        by1 by1Var = chatActivityEnterView.R0;
        if (by1Var != null) {
            if (chatActivityEnterView.E3 != null && (az1Var = chatActivityEnterView.F0) != null && az1Var.getSelectionEnd() != chatActivityEnterView.F0.getSelectionStart()) {
                z = true;
            } else {
                z = false;
            }
            if (by1Var.x != z) {
                by1Var.x = z;
                by1Var.invalidate();
            }
            if (!z && (t06Var = chatActivityEnterView.u7) != null) {
                t06Var.v();
                chatActivityEnterView.u7 = null;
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
                nc1 nc1Var = this.f2;
                if (nc1Var == null) {
                    nc1Var = new nc1(this);
                    this.f2 = nc1Var;
                    nc1Var.h = new Runnable(this) {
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
                                    int i2 = ChatActivityEnterView.U7;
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
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                nc1Var.i = false;
                nc1Var.c = 0;
                nc1Var.a(rectF);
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
                                    int i2 = ChatActivityEnterView.U7;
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
                    cg4.g(e, true);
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
        nwa nwaVar = this.g2.b2;
        if (nwaVar.getForeground() != null) {
            nwaVar.invalidateDrawable(nwaVar.getForeground());
        }
    }
}
