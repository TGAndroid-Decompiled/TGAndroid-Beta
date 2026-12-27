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
public abstract class s12 extends o04 {
    public xd1 i2;
    public final ChatActivityEnterView j2;

    public s12(ChatActivityEnterView chatActivityEnterView, Context context, krd krdVar) {
        super(context, krdVar);
        this.j2 = chatActivityEnterView;
    }

    @Override
    public final void F() {
        t12 t12Var = this.j2.R3;
        if (t12Var != null) {
            t12Var.d1();
        }
    }

    @Override
    public final void G() {
        t12 t12Var = this.j2.R3;
        if (t12Var != null) {
            t12Var.c();
        }
    }

    public final void K(Uri uri, String str) {
        boolean z;
        rx1 rx1Var = this.j2.H3;
        if (rx1Var != null && rx1Var.B()) {
            z = true;
        } else {
            z = false;
        }
        Utilities.e.b(new dr1(this, uri, an.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), z), (byte) 9));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        rx1 rx1Var = chatActivityEnterView.H3;
        if (rx1Var != null && rx1Var.getParentActivity() != null) {
            t17 t17Var = (t17) arrayList.get(0);
            if (chatActivityEnterView.r3) {
                an.x1(this);
                an.i3(new q12(this, arrayList, file, (byte) 0), 100L);
                return;
            }
            PhotoViewer.s0().U1(null, rx1Var, chatActivityEnterView.N4);
            PhotoViewer.s0().p1(arrayList, 0, 2, false, new r12(this, t17Var, file), chatActivityEnterView.H3);
        }
    }

    public final void M(hk3 hk3Var, boolean z, int i, int i2) {
        vh7 threadMessage;
        vh7 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        rx1 rx1Var = chatActivityEnterView.H3;
        vj7 vj7Var = chatActivityEnterView.P0;
        hna hnaVar = null;
        if (vj7Var != null) {
            vj7Var.f(true);
            chatActivityEnterView.P0 = null;
        }
        gx1 gx1Var = chatActivityEnterView.N3;
        if (gx1Var != null && rx1Var != null && gx1Var.f) {
            rx1Var.Jc();
            return;
        }
        o26 o26Var = (o26) hk3Var.b;
        boolean hasMimeType = o26Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.V;
        if (hasMimeType) {
            Uri c = o26Var.c();
            long j = chatActivityEnterView.I3;
            vh7 vh7Var = chatActivityEnterView.L3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            gx1 gx1Var2 = chatActivityEnterView.N3;
            if (rx1Var != null) {
                hnaVar = rx1Var.h7();
            }
            wpa.S(k5Var, null, null, c, null, "image/gif", j, vh7Var, threadMessage2, null, gx1Var2, z, hk3Var, hnaVar);
        } else {
            Uri c2 = o26Var.c();
            long j2 = chatActivityEnterView.I3;
            vh7 vh7Var2 = chatActivityEnterView.L3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            if (rx1Var != null) {
                hnaVar = rx1Var.h7();
            }
            wpa.X(k5Var, c2, j2, vh7Var2, threadMessage, hk3Var, null, z, 0, hnaVar);
        }
        t12 t12Var = chatActivityEnterView.R3;
        if (t12Var != null) {
            t12Var.o(null, true, i, i2, 0L);
        }
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s12.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override
    public final krd getResourcesProvider() {
        return this.j2.N4;
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        rx1 rx1Var = chatActivityEnterView.H3;
        if (rx1Var != null) {
            rx1Var.extendActionMode(menu);
        } else {
            chatActivityEnterView.H0(menu);
        }
    }

    @Override
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection == null) {
            return null;
        }
        try {
            float f = ChatActivityEnterView.s9;
            if (chatActivityEnterView.T2 != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !chatActivityEnterView.o9) {
                q14.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            } else {
                q14.b(editorInfo, null);
            }
            return lxg.a(onCreateInputConnection, editorInfo, new ue1(this, (byte) 15));
        } catch (Throwable th) {
            mk4.g(th, true);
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
        ChatActivityEnterView chatActivityEnterView = this.j2;
        chatActivityEnterView.W = z;
        super.onMeasure(i, i2);
        if (chatActivityEnterView.W) {
            int lineCount = getLineCount();
            chatActivityEnterView.a0 = lineCount;
            if (lineCount > 2 && !TextUtils.isEmpty(getText().toString().trim())) {
                z2 = true;
            } else {
                z2 = false;
            }
            chatActivityEnterView.j2(z2);
            if (chatActivityEnterView.a0 <= 2 || TextUtils.isEmpty(getText().toString().trim())) {
                z3 = false;
            }
            chatActivityEnterView.q2(z3);
        }
        chatActivityEnterView.W = false;
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        t12 t12Var = this.j2.R3;
        if (t12Var != null) {
            t12Var.z();
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        y66 y66Var;
        p02 p02Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.j2;
        t12 t12Var = chatActivityEnterView.R3;
        if (t12Var != null) {
            t12Var.m();
        }
        oz1 oz1Var = chatActivityEnterView.U0;
        if (oz1Var != null) {
            if (chatActivityEnterView.H3 != null && (p02Var = chatActivityEnterView.I0) != null && p02Var.getSelectionEnd() != chatActivityEnterView.I0.getSelectionStart()) {
                z = true;
            } else {
                z = false;
            }
            if (oz1Var.x != z) {
                oz1Var.x = z;
                oz1Var.invalidate();
            }
            if (!z && (y66Var = chatActivityEnterView.Q8) != null) {
                y66Var.v();
                chatActivityEnterView.Q8 = null;
            }
        }
    }

    @Override
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ChatActivityEnterView chatActivityEnterView = this.j2;
            chatActivityEnterView.P2 = true;
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("image/*") && chatActivityEnterView.T2 == null) {
                K(primaryClip.getItemAt(0).getUri(), primaryClip.getDescription().getMimeType(0));
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        if (!chatActivityEnterView.w4 && chatActivityEnterView.t4 == null) {
            if (!chatActivityEnterView.D0 && !chatActivityEnterView.Y0()) {
                xd1 xd1Var = this.i2;
                if (xd1Var == null) {
                    xd1Var = new xd1(this);
                    this.i2 = xd1Var;
                    xd1Var.h = new Runnable(this) {
                        public final s12 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            s12 s12Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = s12Var.j2;
                                    float f = ChatActivityEnterView.s9;
                                    chatActivityEnterView2.p2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = s12Var.j2;
                                    chatActivityEnterView3.d4 = false;
                                    chatActivityEnterView3.v1();
                                    return;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = an.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                xd1Var.i = false;
                xd1Var.c = 0;
                xd1Var.a(rectF);
                return this.i2.b(motionEvent);
            } else if (chatActivityEnterView.Z0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.f2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    requestFocus();
                }
                if (an.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                chatActivityEnterView.o2(i, 0, true, true);
                if (chatActivityEnterView.r4) {
                    chatActivityEnterView.g2(false, true, false, true);
                    chatActivityEnterView.d4 = true;
                    an.i3(new Runnable(this) {
                        public final s12 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            s12 s12Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = s12Var.j2;
                                    float f = ChatActivityEnterView.s9;
                                    chatActivityEnterView2.p2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = s12Var.j2;
                                    chatActivityEnterView3.d4 = false;
                                    chatActivityEnterView3.v1();
                                    return;
                            }
                        }
                    }, 200L);
                    return true;
                }
                chatActivityEnterView.v1();
                return true;
            } else {
                try {
                    return super.onTouchEvent(motionEvent);
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        if (!chatActivityEnterView.D0 && !chatActivityEnterView.Y0()) {
            return false;
        }
        return super.requestFocus(i, rect);
    }

    @Override
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = an.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        b6b b6bVar = this.j2.e2;
        if (b6bVar.getForeground() != null) {
            b6bVar.invalidateDrawable(b6bVar.getForeground());
        }
    }
}
