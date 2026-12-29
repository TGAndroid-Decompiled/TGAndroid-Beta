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
public final class is4 extends FrameLayout implements rle {
    public final boolean a;
    public final CharSequence b;
    public final hs4 c;
    public final mn d;
    public final mn e;
    public final js4 f;

    public is4(js4 js4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        CharSequence spannableStringBuilder;
        int i;
        int i2;
        this.f = js4Var;
        this.a = z;
        String M0 = fj6.M0(2131750569, null);
        String M02 = fj6.M0(2131750568, null);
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
        int i3 = yle.ni;
        textPaint.setColor(yle.q1(0.8f, yle.v0(null, i3, false)));
        y69.o(textPaint, nm.M(15.33f));
        int i4 = yle.i6;
        textPaint2.setColor(yle.v0(null, i4, false));
        y69.o(textPaint2, nm.M(17.0f));
        paint.setColor(yle.v0(null, yle.Ci, false));
        uo uoVar = new uo(false, true, true);
        view.I = uoVar;
        uoVar.n(0.3f, 250L, i63.h);
        uoVar.setCallback(view);
        uoVar.w(nm.M(11.66f));
        uoVar.u(yle.v0(null, yle.X5, false));
        uoVar.x(nm.o());
        uoVar.b = 1;
        int q1 = yle.q1(0.8f, yle.v0(null, i3, false));
        int v0 = yle.v0(null, i4, false);
        mie mieVar = new mie(hs4.a(M0), 15.33f, nm.o());
        mieVar.q(view);
        mieVar.a.setColor(q1);
        view.f = mieVar;
        CharSequence a = hs4.a(spannableStringBuilder);
        mie mieVar2 = new mie(a, 15.33f, nm.o());
        mieVar2.q(view);
        TextPaint textPaint3 = mieVar2.a;
        textPaint3.setColor(v0);
        view.h = mieVar2;
        mieVar2.p(dc7.Q5(oz3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        if (z2) {
            i = 26;
        } else {
            i = 0;
        }
        mieVar2.n(i);
        mie mieVar3 = new mie(hs4.a(M02), 15.33f, nm.o());
        mieVar3.q(view);
        mieVar3.a.setColor(q1);
        view.n = mieVar3;
        float M = nm.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = nm.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, nm.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        view.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, nm.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        view.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = view;
        addView((View) view, euh.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        mn mnVar = new mn(context);
        this.d = mnVar;
        int i5 = yle.A6;
        ane.X(mnVar, i5, null);
        mnVar.setTextSize(1, 20.0f);
        mnVar.setTypeface(nm.o());
        mnVar.setGravity(17);
        mnVar.setLineSpacing(nm.M(-1.0f), 1.0f);
        CharSequence n = oz3.n(new SpannableStringBuilder(charSequence), mnVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = dc7.R5(n, arrayList, mnVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        mnVar.setText(js4Var.F0());
        if (z2) {
            i2 = 26;
        } else {
            i2 = 0;
        }
        mnVar.setCacheType(i2);
        mnVar.setEmojiColor(yle.u0(yle.xi, js4Var.K0));
        addView(mnVar, euh.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        mn mnVar2 = new mn(context);
        this.e = mnVar2;
        ane.X(mnVar2, i5, null);
        mnVar2.setTextSize(1, 14.0f);
        mnVar2.setLines(2);
        mnVar2.setGravity(17);
        mnVar2.setLineSpacing(0.0f, 1.15f);
        addView(mnVar2, euh.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        int i;
        String str;
        int i2;
        js4 js4Var = this.f;
        ArrayList arrayList = js4Var.a2;
        boolean z = js4Var.V1;
        CharSequence charSequence = this.b;
        mn mnVar = this.e;
        if (z) {
            mnVar.setText(nm.W2(fj6.V(null, null, 2131750555, charSequence)));
        } else if (this.a) {
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            hs4 hs4Var = this.c;
            uo uoVar = hs4Var.I;
            if (i > 0) {
                str = mob.j(i, "+");
            } else {
                str = "";
            }
            uoVar.t(str, false, true);
            hs4Var.invalidate();
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList != null) {
                    i2 = arrayList.size();
                } else {
                    i2 = 0;
                }
                mnVar.setText(nm.W2(fj6.F("FolderLinkSubtitleChats", i2, charSequence)));
                return;
            }
            mnVar.setText(nm.W2(fj6.V(null, null, 2131750559, charSequence)));
        } else if (arrayList != null && !arrayList.isEmpty()) {
            mnVar.setText(nm.W2(fj6.V(null, null, 2131750560, charSequence)));
        } else {
            mnVar.setText(nm.W2(fj6.V(null, null, 2131750559, charSequence)));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(172.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            mn mnVar = this.d;
            if (mnVar != null) {
                int i = yle.xi;
                js4 js4Var = this.f;
                int i2 = js4.z2;
                mnVar.setEmojiColor(yle.u0(i, js4Var.K0));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
