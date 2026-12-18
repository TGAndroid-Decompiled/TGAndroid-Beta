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
public abstract class b12 extends lz3 {
    public ed1 i2;
    public final ChatActivityEnterView j2;

    public b12(ChatActivityEnterView chatActivityEnterView, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.j2 = chatActivityEnterView;
    }

    @Override
    public final void F() {
        c12 c12Var = this.j2.R3;
        if (c12Var != null) {
            c12Var.d1();
        }
    }

    @Override
    public final void G() {
        c12 c12Var = this.j2.R3;
        if (c12Var != null) {
            c12Var.c();
        }
    }

    public final void K(Uri uri, String str) {
        boolean z;
        zw1 zw1Var = this.j2.H3;
        if (zw1Var != null && zw1Var.B()) {
            z = true;
        } else {
            z = false;
        }
        Utilities.e.b(new hq1(this, uri, cm.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), z), (byte) 9));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        zw1 zw1Var = chatActivityEnterView.H3;
        if (zw1Var != null && zw1Var.getParentActivity() != null) {
            p07 p07Var = (p07) arrayList.get(0);
            if (chatActivityEnterView.r3) {
                cm.w1(this);
                cm.g3(new z02(this, arrayList, file, (byte) 0), 100L);
                return;
            }
            PhotoViewer.q0().T1(null, zw1Var, chatActivityEnterView.N4);
            PhotoViewer.q0().o1(arrayList, 0, 2, false, new a12(this, p07Var, file), chatActivityEnterView.H3);
        }
    }

    public final void M(kn4 kn4Var, boolean z, int i, int i2) {
        ug7 threadMessage;
        ug7 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        zw1 zw1Var = chatActivityEnterView.H3;
        ui7 ui7Var = chatActivityEnterView.P0;
        yla ylaVar = null;
        if (ui7Var != null) {
            ui7Var.f(true);
            chatActivityEnterView.P0 = null;
        }
        ow1 ow1Var = chatActivityEnterView.N3;
        if (ow1Var != null && zw1Var != null && ow1Var.f) {
            zw1Var.Ac();
            return;
        }
        p16 p16Var = (p16) kn4Var.a;
        boolean hasMimeType = p16Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.V;
        if (hasMimeType) {
            Uri d = p16Var.d();
            long j = chatActivityEnterView.I3;
            ug7 ug7Var = chatActivityEnterView.L3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            ow1 ow1Var2 = chatActivityEnterView.N3;
            if (zw1Var != null) {
                ylaVar = zw1Var.d7();
            }
            noa.S(k5Var, null, null, d, null, "image/gif", j, ug7Var, threadMessage2, null, ow1Var2, z, kn4Var, ylaVar);
        } else {
            Uri d2 = p16Var.d();
            long j2 = chatActivityEnterView.I3;
            ug7 ug7Var2 = chatActivityEnterView.L3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            if (zw1Var != null) {
                ylaVar = zw1Var.d7();
            }
            noa.X(k5Var, d2, j2, ug7Var2, threadMessage, kn4Var, null, z, 0, ylaVar);
        }
        c12 c12Var = chatActivityEnterView.R3;
        if (c12Var != null) {
            c12Var.o(null, true, i, i2, 0L);
        }
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b12.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override
    public final f6c getResourcesProvider() {
        return this.j2.N4;
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        zw1 zw1Var = chatActivityEnterView.H3;
        if (zw1Var != null) {
            zw1Var.extendActionMode(menu);
        } else {
            chatActivityEnterView.G0(menu);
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
            float f = ChatActivityEnterView.j9;
            if (chatActivityEnterView.T2 != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !chatActivityEnterView.f9) {
                o04.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            } else {
                o04.b(editorInfo, null);
            }
            return rbf.a(onCreateInputConnection, editorInfo, new wf1(this, (byte) 13));
        } catch (Throwable th) {
            pj4.g(th, true);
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
            chatActivityEnterView.f2(z2);
            if (chatActivityEnterView.a0 <= 2 || TextUtils.isEmpty(getText().toString().trim())) {
                z3 = false;
            }
            chatActivityEnterView.m2(z3);
        }
        chatActivityEnterView.W = false;
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        c12 c12Var = this.j2.R3;
        if (c12Var != null) {
            c12Var.C();
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        y56 y56Var;
        yz1 yz1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.j2;
        c12 c12Var = chatActivityEnterView.R3;
        if (c12Var != null) {
            c12Var.n();
        }
        xy1 xy1Var = chatActivityEnterView.U0;
        if (xy1Var != null) {
            if (chatActivityEnterView.H3 != null && (yz1Var = chatActivityEnterView.I0) != null && yz1Var.getSelectionEnd() != chatActivityEnterView.I0.getSelectionStart()) {
                z = true;
            } else {
                z = false;
            }
            if (xy1Var.x != z) {
                xy1Var.x = z;
                xy1Var.invalidate();
            }
            if (!z && (y56Var = chatActivityEnterView.H8) != null) {
                y56Var.v();
                chatActivityEnterView.H8 = null;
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
            if (!chatActivityEnterView.D0 && !chatActivityEnterView.V0()) {
                ed1 ed1Var = this.i2;
                if (ed1Var == null) {
                    ed1Var = new ed1(this);
                    this.i2 = ed1Var;
                    ed1Var.h = new Runnable(this) {
                        public final b12 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            b12 b12Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = b12Var.j2;
                                    float f = ChatActivityEnterView.j9;
                                    chatActivityEnterView2.l2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = b12Var.j2;
                                    chatActivityEnterView3.d4 = false;
                                    chatActivityEnterView3.r1();
                                    return;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = cm.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                ed1Var.i = false;
                ed1Var.c = 0;
                ed1Var.a(rectF);
                return this.i2.b(motionEvent);
            } else if (chatActivityEnterView.W0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.b2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    requestFocus();
                }
                if (cm.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                chatActivityEnterView.k2(i, 0, true, true);
                if (chatActivityEnterView.r4) {
                    chatActivityEnterView.c2(false, true, false, true);
                    chatActivityEnterView.d4 = true;
                    cm.g3(new Runnable(this) {
                        public final b12 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            b12 b12Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = b12Var.j2;
                                    float f = ChatActivityEnterView.j9;
                                    chatActivityEnterView2.l2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = b12Var.j2;
                                    chatActivityEnterView3.d4 = false;
                                    chatActivityEnterView3.r1();
                                    return;
                            }
                        }
                    }, 200L);
                    return true;
                }
                chatActivityEnterView.r1();
                return true;
            } else {
                try {
                    return super.onTouchEvent(motionEvent);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        if (!chatActivityEnterView.D0 && !chatActivityEnterView.V0()) {
            return false;
        }
        return super.requestFocus(i, rect);
    }

    @Override
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = cm.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        l4b l4bVar = this.j2.e2;
        if (l4bVar.getForeground() != null) {
            l4bVar.invalidateDrawable(l4bVar.getForeground());
        }
    }
}
