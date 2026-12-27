package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class p02 extends s12 {
    public boolean k2;
    public float l2;
    public float m2;
    public boolean n2;
    public final ChatActivityEnterView o2;

    public p02(ChatActivityEnterView chatActivityEnterView, Context context, krd krdVar) {
        super(chatActivityEnterView, context, krdVar);
        this.o2 = chatActivityEnterView;
        this.k2 = true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChatActivityEnterView chatActivityEnterView = this.o2;
        rx1 rx1Var = chatActivityEnterView.H3;
        View view = chatActivityEnterView.v6;
        if (view != null) {
            setWindowView(view);
        } else if (rx1Var != null && rx1Var.getParentLayout() != null && ((ActionBarLayout) rx1Var.getParentLayout()).b) {
            setWindowView(rx1Var.getParentLayout().getWindow().getDecorView());
        } else {
            setWindowView(chatActivityEnterView.G3.getWindow().getDecorView());
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p02.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.o2;
        if (chatActivityEnterView.a0 != chatActivityEnterView.I0.getLineCount()) {
            boolean z2 = false;
            if (chatActivityEnterView.I0.getLineCount() > 2 && chatActivityEnterView.I0.getText() != null && !TextUtils.isEmpty(chatActivityEnterView.I0.getText().toString().trim())) {
                z = true;
            } else {
                z = false;
            }
            chatActivityEnterView.j2(z);
            if (chatActivityEnterView.I0.getLineCount() > 2 && chatActivityEnterView.I0.getText() != null && !TextUtils.isEmpty(chatActivityEnterView.I0.getText().toString().trim())) {
                z2 = true;
            }
            chatActivityEnterView.q2(z2);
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
                            ArrayList z = b0a.z(htmlText, hashMap);
                            if (!z.isEmpty()) {
                                if (z0a.d(z, hashMap)) {
                                    kq7.w1(chatActivityEnterView.U);
                                    boolean z2 = a41.a;
                                    int max = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                    int min = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                    chatActivityEnterView.x1(chatActivityEnterView.I0.getText().subSequence(0, Math.min(max, min)), chatActivityEnterView.I0.getText().subSequence(Math.max(max, min), chatActivityEnterView.I0.getText().length()), htmlText);
                                    return true;
                                }
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z0a.f(z, false));
                                p24.m(spannableStringBuilder, chatActivityEnterView.I0.getPaint().getFontMetricsInt(), false, null, 0);
                                ao[] aoVarArr = (ao[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ao.class);
                                if (aoVarArr != null) {
                                    for (ao aoVar : aoVarArr) {
                                        aoVar.applyFontMetrics(chatActivityEnterView.I0.getPaint().getFontMetricsInt(), pn.f());
                                    }
                                }
                                int max2 = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                int min2 = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                fj9[] fj9VarArr = (fj9[]) chatActivityEnterView.I0.getText().getSpans(max2, min2, fj9.class);
                                if (fj9VarArr != null && fj9VarArr.length > 0) {
                                    fj9[] fj9VarArr2 = (fj9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fj9.class);
                                    for (int i2 = 0; i2 < fj9VarArr2.length; i2++) {
                                        spannableStringBuilder.removeSpan(fj9VarArr2[i2]);
                                        spannableStringBuilder.removeSpan(fj9VarArr2[i2].a);
                                    }
                                } else {
                                    gj9.c(spannableStringBuilder);
                                }
                                p02 p02Var = chatActivityEnterView.I0;
                                p02Var.setText(p02Var.getText().replace(max2, min2, spannableStringBuilder));
                                chatActivityEnterView.I0.setSelection(Math.min(max2 + spannableStringBuilder.length(), chatActivityEnterView.I0.getText().length()));
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        }
        return super.onTextContextMenuItem(i);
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
                if (Math.abs(motionEvent.getX() - this.l2) > an.e || Math.abs(motionEvent.getY() - this.m2) > an.e) {
                    this.n2 = false;
                }
            } else if (this.n2) {
                if (chatActivityEnterView.R3 != null) {
                    qsd.l(this, 36, ord.gg, chatActivityEnterView.N4);
                    chatActivityEnterView.R3.G0();
                }
                p02 p02Var = chatActivityEnterView.I0;
                if (p02Var != null && !an.J3(p02Var)) {
                    chatActivityEnterView.I0.clearFocus();
                    chatActivityEnterView.I0.requestFocus();
                }
            }
            return this.n2;
        }
        if (motionEvent.getAction() == 0 && chatActivityEnterView.R3 != null) {
            qsd.l(this, 36, ord.gg, chatActivityEnterView.N4);
            chatActivityEnterView.R3.G0();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void setOffsetY(float f) {
        super.setOffsetY(f);
        this.o2.q2.invalidate();
    }
}
