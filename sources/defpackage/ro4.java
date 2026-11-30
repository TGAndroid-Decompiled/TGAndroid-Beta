package defpackage;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class ro4 extends FrameLayout implements qrb {
    public final boolean a;
    public final CharSequence b;
    public final qo4 c;
    public final gm d;
    public final gm e;
    public final so4 f;

    public ro4(so4 so4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        CharSequence spannableStringBuilder;
        int i;
        int i2;
        this.f = so4Var;
        this.a = z;
        String M0 = xd6.M0(2131750603, null);
        String M02 = xd6.M0(2131750602, null);
        if (charSequence == null) {
            spannableStringBuilder = "";
        } else {
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
        }
        ?? view = new View(context);
        TextPaint textPaint = new TextPaint(1);
        view.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        view.b = textPaint2;
        Paint paint = new Paint(1);
        view.c = paint;
        view.d = new Path();
        float[] fArr = new float[8];
        view.e = fArr;
        Paint paint2 = new Paint(1);
        view.w = paint2;
        Paint paint3 = new Paint(1);
        view.x = paint3;
        view.y = new Matrix();
        view.E = new Matrix();
        int i3 = xrb.vi;
        textPaint.setColor(xrb.p1(0.8f, xrb.w0(null, i3, false)));
        jl9.o(textPaint, hl.M(15.33f));
        int i4 = xrb.o6;
        textPaint2.setColor(xrb.w0(null, i4, false));
        jl9.o(textPaint2, hl.M(17.0f));
        paint.setColor(xrb.w0(null, xrb.Ki, false));
        hn hnVar = new hn(false, true, true);
        view.F = hnVar;
        hnVar.n(0.3f, 250L, v43.h);
        hnVar.setCallback(view);
        hnVar.w(hl.M(11.66f));
        hnVar.u(xrb.w0(null, xrb.d6, false));
        hnVar.x(hl.o());
        hnVar.b = 1;
        int p1 = xrb.p1(0.8f, xrb.w0(null, i3, false));
        int w0 = xrb.w0(null, i4, false);
        mob mobVar = new mob(qo4.a(M0), 15.33f, hl.o());
        mobVar.q(view);
        mobVar.a.setColor(p1);
        view.f = mobVar;
        CharSequence a = qo4.a(spannableStringBuilder);
        mob mobVar2 = new mob(a, 15.33f, hl.o());
        mobVar2.q(view);
        TextPaint textPaint3 = mobVar2.a;
        textPaint3.setColor(w0);
        view.h = mobVar2;
        mobVar2.p(a77.A5(bw3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        if (z2) {
            i = 26;
        } else {
            i = 0;
        }
        mobVar2.n(i);
        mob mobVar3 = new mob(qo4.a(M02), 15.33f, hl.o());
        mobVar3.q(view);
        mobVar3.a.setColor(p1);
        view.n = mobVar3;
        float M = hl.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = hl.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, hl.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        view.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, hl.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        view.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = view;
        addView((View) view, rwe.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        gm gmVar = new gm(context);
        this.d = gmVar;
        int i5 = xrb.G6;
        vsb.X(gmVar, i5, null);
        gmVar.setTextSize(1, 20.0f);
        gmVar.setTypeface(hl.o());
        gmVar.setGravity(17);
        gmVar.setLineSpacing(hl.M(-1.0f), 1.0f);
        CharSequence n = bw3.n(new SpannableStringBuilder(charSequence), gmVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = a77.B5(n, arrayList, gmVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        gmVar.setText(so4Var.K0());
        if (z2) {
            i2 = 26;
        } else {
            i2 = 0;
        }
        gmVar.setCacheType(i2);
        gmVar.setEmojiColor(xrb.v0(xrb.Fi, so4Var.J0));
        addView(gmVar, rwe.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        gm gmVar2 = new gm(context);
        this.e = gmVar2;
        vsb.X(gmVar2, i5, null);
        gmVar2.setTextSize(1, 14.0f);
        gmVar2.setLines(2);
        gmVar2.setGravity(17);
        gmVar2.setLineSpacing(0.0f, 1.15f);
        addView(gmVar2, rwe.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        int i;
        String str;
        int i2;
        so4 so4Var = this.f;
        ArrayList arrayList = so4Var.b2;
        boolean z = so4Var.W1;
        CharSequence charSequence = this.b;
        gm gmVar = this.e;
        if (z) {
            gmVar.setText(hl.S2(xd6.V(null, null, 2131750589, charSequence)));
        } else if (this.a) {
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            qo4 qo4Var = this.c;
            hn hnVar = qo4Var.F;
            if (i > 0) {
                str = jl9.j(i, "+");
            } else {
                str = "";
            }
            hnVar.t(str, false, true);
            qo4Var.invalidate();
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList != null) {
                    i2 = arrayList.size();
                } else {
                    i2 = 0;
                }
                gmVar.setText(hl.S2(xd6.F("FolderLinkSubtitleChats", i2, charSequence)));
                return;
            }
            gmVar.setText(hl.S2(xd6.V(null, null, 2131750593, charSequence)));
        } else if (arrayList != null && !arrayList.isEmpty()) {
            gmVar.setText(hl.S2(xd6.V(null, null, 2131750594, charSequence)));
        } else {
            gmVar.setText(hl.S2(xd6.V(null, null, 2131750593, charSequence)));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(172.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            gm gmVar = this.d;
            if (gmVar != null) {
                int i = xrb.Fi;
                so4 so4Var = this.f;
                int i2 = so4.A2;
                gmVar.setEmojiColor(xrb.v0(i, so4Var.J0));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
