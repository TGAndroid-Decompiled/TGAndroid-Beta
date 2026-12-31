package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.PhotoViewer;
public final class ux1 extends xv3 {
    public bc1 i2;
    public final ChatActivityEnterView j2;
    public boolean k2;
    public float l2;
    public float m2;
    public boolean n2;
    public final ChatActivityEnterView o2;

    public ux1(ChatActivityEnterView chatActivityEnterView, Context context, wue wueVar) {
        super(context, wueVar);
        this.o2 = chatActivityEnterView;
        this.j2 = chatActivityEnterView;
        this.k2 = true;
    }

    @Override
    public final void F() {
        vy1 vy1Var = this.j2.R3;
        if (vy1Var != null) {
            vy1Var.V0();
        }
    }

    @Override
    public final void G() {
        vy1 vy1Var = this.j2.R3;
        if (vy1Var != null) {
            vy1Var.j();
        }
    }

    public final void K(Uri uri, String str) {
        boolean z;
        wu1 wu1Var = this.j2.H3;
        if (wu1Var != null && wu1Var.B()) {
            z = true;
        } else {
            z = false;
        }
        Utilities.e.b(new qo1(this, uri, pm.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), z), (byte) 10));
    }

    public final void L(int i, int i2) {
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
            chatActivityEnterView.k2(z2);
            if (chatActivityEnterView.a0 <= 2 || TextUtils.isEmpty(getText().toString().trim())) {
                z3 = false;
            }
            chatActivityEnterView.r2(z3);
        }
        chatActivityEnterView.W = false;
    }

    public final boolean M(int i) {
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

    public final boolean N(MotionEvent motionEvent) {
        int i;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        if (!chatActivityEnterView.w4 && chatActivityEnterView.t4 == null) {
            if (!chatActivityEnterView.D0 && !chatActivityEnterView.Z0()) {
                bc1 bc1Var = this.i2;
                if (bc1Var == null) {
                    bc1Var = new bc1(this);
                    this.i2 = bc1Var;
                    bc1Var.h = new sy1(this, (byte) 0);
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = pm.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                bc1Var.i = false;
                bc1Var.c = 0;
                bc1Var.a(rectF);
                return this.i2.b(motionEvent);
            } else if (chatActivityEnterView.a1() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.g2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    requestFocus();
                }
                if (pm.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                chatActivityEnterView.p2(i, 0, true, true);
                if (chatActivityEnterView.r4) {
                    chatActivityEnterView.h2(false, true, false, true);
                    chatActivityEnterView.d4 = true;
                    pm.i3(new sy1(this, (byte) 1), 200L);
                    return true;
                }
                chatActivityEnterView.w1();
                return true;
            } else {
                try {
                    return super.onTouchEvent(motionEvent);
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        }
        return false;
    }

    public final void O(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        wu1 wu1Var = chatActivityEnterView.H3;
        if (wu1Var != null && wu1Var.getParentActivity() != null) {
            ds6 ds6Var = (ds6) arrayList.get(0);
            if (chatActivityEnterView.r3) {
                pm.x1(this);
                pm.i3(new ty1(this, arrayList, file, (byte) 0), 100L);
                return;
            }
            PhotoViewer.q0().U1(null, wu1Var, chatActivityEnterView.N4);
            PhotoViewer.q0().p1(arrayList, 0, 2, false, new uy1(this, ds6Var, file), chatActivityEnterView.H3);
        }
    }

    public final void P(lh3 lh3Var, boolean z, int i, int i2) {
        z77 threadMessage;
        z77 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        wu1 wu1Var = chatActivityEnterView.H3;
        w97 w97Var = chatActivityEnterView.P0;
        v8a v8aVar = null;
        if (w97Var != null) {
            w97Var.f(true);
            chatActivityEnterView.P0 = null;
        }
        nu1 nu1Var = chatActivityEnterView.N3;
        if (nu1Var != null && wu1Var != null && nu1Var.f) {
            wu1Var.Lc();
            return;
        }
        qt5 qt5Var = (qt5) lh3Var.b;
        boolean hasMimeType = qt5Var.getDescription().hasMimeType("image/gif");
        l5 l5Var = chatActivityEnterView.V;
        if (hasMimeType) {
            Uri a = qt5Var.a();
            long j = chatActivityEnterView.I3;
            z77 z77Var = chatActivityEnterView.L3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            nu1 nu1Var2 = chatActivityEnterView.N3;
            if (wu1Var != null) {
                v8aVar = wu1Var.h7();
            }
            hba.S(l5Var, null, null, a, null, "image/gif", j, z77Var, threadMessage2, null, nu1Var2, z, lh3Var, v8aVar);
        } else {
            Uri a2 = qt5Var.a();
            long j2 = chatActivityEnterView.I3;
            z77 z77Var2 = chatActivityEnterView.L3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            if (wu1Var != null) {
                v8aVar = wu1Var.h7();
            }
            hba.X(l5Var, a2, j2, z77Var2, threadMessage, lh3Var, null, z, 0, v8aVar);
        }
        vy1 vy1Var = chatActivityEnterView.R3;
        if (vy1Var != null) {
            vy1Var.K(null, true, i, i2, 0L);
        }
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ux1.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override
    public final wue getResourcesProvider() {
        return this.j2.N4;
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        wu1 wu1Var = chatActivityEnterView.H3;
        if (wu1Var != null) {
            wu1Var.extendActionMode(menu);
        } else {
            chatActivityEnterView.H0(menu);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChatActivityEnterView chatActivityEnterView = this.o2;
        wu1 wu1Var = chatActivityEnterView.H3;
        View view = chatActivityEnterView.v6;
        if (view != null) {
            setWindowView(view);
        } else if (wu1Var != null && wu1Var.getParentLayout() != null && ((ActionBarLayout) wu1Var.getParentLayout()).b) {
            setWindowView(wu1Var.getParentLayout().getWindow().getDecorView());
        } else {
            setWindowView(chatActivityEnterView.G3.getWindow().getDecorView());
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
                yw3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            } else {
                yw3.b(editorInfo, null);
            }
            return a1i.a(onCreateInputConnection, editorInfo, new xc1(this, (byte) 15));
        } catch (Throwable th) {
            qe4.g(th, true);
            return onCreateInputConnection;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ux1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        L(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.o2;
        if (chatActivityEnterView.a0 != chatActivityEnterView.I0.getLineCount()) {
            boolean z2 = false;
            if (chatActivityEnterView.I0.getLineCount() > 2 && chatActivityEnterView.I0.getText() != null && !TextUtils.isEmpty(chatActivityEnterView.I0.getText().toString().trim())) {
                z = true;
            } else {
                z = false;
            }
            chatActivityEnterView.k2(z);
            if (chatActivityEnterView.I0.getLineCount() > 2 && chatActivityEnterView.I0.getText() != null && !TextUtils.isEmpty(chatActivityEnterView.I0.getText().toString().trim())) {
                z2 = true;
            }
            chatActivityEnterView.r2(z2);
        }
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        vy1 vy1Var = this.j2.R3;
        if (vy1Var != null) {
            vy1Var.W();
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        wx5 wx5Var;
        ux1 ux1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.j2;
        vy1 vy1Var = chatActivityEnterView.R3;
        if (vy1Var != null) {
            vy1Var.I();
        }
        tw1 tw1Var = chatActivityEnterView.U0;
        if (tw1Var != null) {
            if (chatActivityEnterView.H3 != null && (ux1Var = chatActivityEnterView.I0) != null && ux1Var.getSelectionEnd() != chatActivityEnterView.I0.getSelectionStart()) {
                z = true;
            } else {
                z = false;
            }
            if (tw1Var.x != z) {
                tw1Var.x = z;
                tw1Var.invalidate();
            }
            if (!z && (wx5Var = chatActivityEnterView.Q8) != null) {
                wx5Var.v();
                chatActivityEnterView.Q8 = null;
            }
        }
    }

    @Override
    public final boolean onTextContextMenuItem(int i) {
        ClipData primaryClip;
        if (i == 16908322) {
            float f = ChatActivityEnterView.s9;
            ChatActivityEnterView chatActivityEnterView = this.o2;
            if (chatActivityEnterView.I0 != null) {
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) chatActivityEnterView.getContext().getSystemService("clipboard");
                    if (clipboardManager == null) {
                        primaryClip = null;
                    } else {
                        primaryClip = clipboardManager.getPrimaryClip();
                    }
                    if (primaryClip != null && primaryClip.getItemCount() >= 1 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                        String htmlText = primaryClip.getItemAt(0).getHtmlText();
                        if (!TextUtils.isEmpty(htmlText)) {
                            HashMap hashMap = new HashMap();
                            ArrayList z = vm9.z(htmlText, hashMap);
                            if (!z.isEmpty()) {
                                if (tn9.d(z, hashMap)) {
                                    gg7.w1(chatActivityEnterView.U);
                                    boolean z2 = n21.a;
                                    int max = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                    int min = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                    chatActivityEnterView.y1(chatActivityEnterView.I0.getText().subSequence(0, Math.min(max, min)), chatActivityEnterView.I0.getText().subSequence(Math.max(max, min), chatActivityEnterView.I0.getText().length()), htmlText);
                                    return true;
                                }
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tn9.f(z, false));
                                wx3.m(spannableStringBuilder, chatActivityEnterView.I0.getPaint().getFontMetricsInt(), false, null, 0);
                                pn[] pnVarArr = (pn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pn.class);
                                if (pnVarArr != null) {
                                    for (pn pnVar : pnVarArr) {
                                        pnVar.applyFontMetrics(chatActivityEnterView.I0.getPaint().getFontMetricsInt(), en.f());
                                    }
                                }
                                int max2 = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                int min2 = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                p69[] p69VarArr = (p69[]) chatActivityEnterView.I0.getText().getSpans(max2, min2, p69.class);
                                if (p69VarArr != null && p69VarArr.length > 0) {
                                    p69[] p69VarArr2 = (p69[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), p69.class);
                                    for (int i2 = 0; i2 < p69VarArr2.length; i2++) {
                                        spannableStringBuilder.removeSpan(p69VarArr2[i2]);
                                        spannableStringBuilder.removeSpan(p69VarArr2[i2].a);
                                    }
                                } else {
                                    q69.c(spannableStringBuilder);
                                }
                                ux1 ux1Var = chatActivityEnterView.I0;
                                ux1Var.setText(ux1Var.getText().replace(max2, min2, spannableStringBuilder));
                                chatActivityEnterView.I0.setSelection(Math.min(max2 + spannableStringBuilder.length(), chatActivityEnterView.I0.getText().length()));
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        }
        return M(i);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.o2;
        if (chatActivityEnterView.B()) {
            if (motionEvent.getAction() == 0) {
                this.l2 = motionEvent.getX();
                this.m2 = motionEvent.getY();
                this.n2 = true;
            } else if (this.n2 && motionEvent.getAction() == 2) {
                if (Math.abs(motionEvent.getX() - this.l2) > pm.e || Math.abs(motionEvent.getY() - this.m2) > pm.e) {
                    this.n2 = false;
                }
            } else if (this.n2) {
                if (chatActivityEnterView.R3 != null) {
                    bwe.l(this, 36, ave.gg, chatActivityEnterView.N4);
                    chatActivityEnterView.R3.B0();
                }
                ux1 ux1Var = chatActivityEnterView.I0;
                if (ux1Var != null && !pm.J3(ux1Var)) {
                    chatActivityEnterView.I0.clearFocus();
                    chatActivityEnterView.I0.requestFocus();
                }
            }
            return this.n2;
        }
        if (motionEvent.getAction() == 0 && chatActivityEnterView.R3 != null) {
            bwe.l(this, 36, ave.gg, chatActivityEnterView.N4);
            chatActivityEnterView.R3.B0();
        }
        return N(motionEvent);
    }

    @Override
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        if (!chatActivityEnterView.D0 && !chatActivityEnterView.Z0()) {
            return false;
        }
        return super.requestFocus(i, rect);
    }

    @Override
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = pm.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override
    public final void setOffsetY(float f) {
        super.setOffsetY(f);
        cqa cqaVar = this.j2.e2;
        if (cqaVar.getForeground() != null) {
            cqaVar.invalidateDrawable(cqaVar.getForeground());
        }
        this.o2.q2.invalidate();
    }
}
