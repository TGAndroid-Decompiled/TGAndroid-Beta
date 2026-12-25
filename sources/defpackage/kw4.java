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
public final class kw4 extends FrameLayout implements w6c {
    public final boolean a;
    public final CharSequence b;
    public final jw4 c;
    public final bo d;
    public final bo e;
    public final lw4 f;

    public kw4(lw4 lw4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        CharSequence spannableStringBuilder;
        int i;
        int i2;
        this.f = lw4Var;
        this.a = z;
        String M0 = uo6.M0(2131750569, null);
        String M02 = uo6.M0(2131750568, null);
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
        view.H = new Matrix();
        int i3 = d7c.ni;
        textPaint.setColor(d7c.q1(0.8f, d7c.v0(null, i3, false)));
        hd9.o(textPaint, cn.M(15.33f));
        int i4 = d7c.i6;
        textPaint2.setColor(d7c.v0(null, i4, false));
        hd9.o(textPaint2, cn.M(17.0f));
        paint.setColor(d7c.v0(null, d7c.Ci, false));
        jp jpVar = new jp(false, true, true);
        view.I = jpVar;
        jpVar.n(0.3f, 250L, k93.h);
        jpVar.setCallback(view);
        jpVar.w(cn.M(11.66f));
        jpVar.u(d7c.v0(null, d7c.X5, false));
        jpVar.x(cn.o());
        jpVar.b = 1;
        int q1 = d7c.q1(0.8f, d7c.v0(null, i3, false));
        int v0 = d7c.v0(null, i4, false);
        t3c t3cVar = new t3c(jw4.a(M0), 15.33f, cn.o());
        t3cVar.q(view);
        t3cVar.a.setColor(q1);
        view.f = t3cVar;
        CharSequence a = jw4.a(spannableStringBuilder);
        t3c t3cVar2 = new t3c(a, 15.33f, cn.o());
        t3cVar2.q(view);
        TextPaint textPaint3 = t3cVar2.a;
        textPaint3.setColor(v0);
        view.h = t3cVar2;
        t3cVar2.p(qh7.O5(s24.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        if (z2) {
            i = 26;
        } else {
            i = 0;
        }
        t3cVar2.n(i);
        t3c t3cVar3 = new t3c(jw4.a(M02), 15.33f, cn.o());
        t3cVar3.q(view);
        t3cVar3.a.setColor(q1);
        view.n = t3cVar3;
        float M = cn.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = cn.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, cn.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        view.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, cn.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        view.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = view;
        addView((View) view, eff.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        bo boVar = new bo(context);
        this.d = boVar;
        int i5 = d7c.A6;
        f8c.X(boVar, i5, null);
        boVar.setTextSize(1, 20.0f);
        boVar.setTypeface(cn.o());
        boVar.setGravity(17);
        boVar.setLineSpacing(cn.M(-1.0f), 1.0f);
        CharSequence n = s24.n(new SpannableStringBuilder(charSequence), boVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = qh7.P5(n, arrayList, boVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        boVar.setText(lw4Var.F0());
        if (z2) {
            i2 = 26;
        } else {
            i2 = 0;
        }
        boVar.setCacheType(i2);
        boVar.setEmojiColor(d7c.u0(d7c.xi, lw4Var.K0));
        addView(boVar, eff.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        bo boVar2 = new bo(context);
        this.e = boVar2;
        f8c.X(boVar2, i5, null);
        boVar2.setTextSize(1, 14.0f);
        boVar2.setLines(2);
        boVar2.setGravity(17);
        boVar2.setLineSpacing(0.0f, 1.15f);
        addView(boVar2, eff.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        int i;
        String str;
        int i2;
        lw4 lw4Var = this.f;
        ArrayList arrayList = lw4Var.a2;
        boolean z = lw4Var.V1;
        CharSequence charSequence = this.b;
        bo boVar = this.e;
        if (z) {
            boVar.setText(cn.V2(uo6.V(null, null, 2131750555, charSequence)));
        } else if (this.a) {
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            jw4 jw4Var = this.c;
            jp jpVar = jw4Var.I;
            if (i > 0) {
                str = bxb.i(i, "+");
            } else {
                str = "";
            }
            jpVar.t(str, false, true);
            jw4Var.invalidate();
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList != null) {
                    i2 = arrayList.size();
                } else {
                    i2 = 0;
                }
                boVar.setText(cn.V2(uo6.F("FolderLinkSubtitleChats", i2, charSequence)));
                return;
            }
            boVar.setText(cn.V2(uo6.V(null, null, 2131750559, charSequence)));
        } else if (arrayList != null && !arrayList.isEmpty()) {
            boVar.setText(cn.V2(uo6.V(null, null, 2131750560, charSequence)));
        } else {
            boVar.setText(cn.V2(uo6.V(null, null, 2131750559, charSequence)));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(172.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            bo boVar = this.d;
            if (boVar != null) {
                int i = d7c.xi;
                lw4 lw4Var = this.f;
                int i2 = lw4.z2;
                boVar.setEmojiColor(d7c.u0(i, lw4Var.K0));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
