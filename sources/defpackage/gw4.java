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
public final class gw4 extends FrameLayout implements hrd {
    public final boolean a;
    public final CharSequence b;
    public final fw4 c;
    public final zn d;
    public final zn e;
    public final hw4 f;

    public gw4(hw4 hw4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        CharSequence spannableStringBuilder;
        int i;
        int i2;
        this.f = hw4Var;
        this.a = z;
        String M0 = qo6.M0(2131750569, null);
        String M02 = qo6.M0(2131750568, null);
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
        int i3 = ord.ni;
        textPaint.setColor(ord.q1(0.8f, ord.v0(null, i3, false)));
        de9.o(textPaint, an.M(15.33f));
        int i4 = ord.i6;
        textPaint2.setColor(ord.v0(null, i4, false));
        de9.o(textPaint2, an.M(17.0f));
        paint.setColor(ord.v0(null, ord.Ci, false));
        hp hpVar = new hp(false, true, true);
        view.I = hpVar;
        hpVar.n(0.3f, 250L, d93.h);
        hpVar.setCallback(view);
        hpVar.w(an.M(11.66f));
        hpVar.u(ord.v0(null, ord.X5, false));
        hpVar.x(an.o());
        hpVar.b = 1;
        int q1 = ord.q1(0.8f, ord.v0(null, i3, false));
        int v0 = ord.v0(null, i4, false);
        eod eodVar = new eod(fw4.a(M0), 15.33f, an.o());
        eodVar.q(view);
        eodVar.a.setColor(q1);
        view.f = eodVar;
        CharSequence a = fw4.a(spannableStringBuilder);
        eod eodVar2 = new eod(a, 15.33f, an.o());
        eodVar2.q(view);
        TextPaint textPaint3 = eodVar2.a;
        textPaint3.setColor(v0);
        view.h = eodVar2;
        eodVar2.p(vh7.O5(p24.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        if (z2) {
            i = 26;
        } else {
            i = 0;
        }
        eodVar2.n(i);
        eod eodVar3 = new eod(fw4.a(M02), 15.33f, an.o());
        eodVar3.q(view);
        eodVar3.a.setColor(q1);
        view.n = eodVar3;
        float M = an.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = an.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, an.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        view.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, an.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        view.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = view;
        addView((View) view, tzg.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        zn znVar = new zn(context);
        this.d = znVar;
        int i5 = ord.A6;
        qsd.X(znVar, i5, null);
        znVar.setTextSize(1, 20.0f);
        znVar.setTypeface(an.o());
        znVar.setGravity(17);
        znVar.setLineSpacing(an.M(-1.0f), 1.0f);
        CharSequence n = p24.n(new SpannableStringBuilder(charSequence), znVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = vh7.P5(n, arrayList, znVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        znVar.setText(hw4Var.F0());
        if (z2) {
            i2 = 26;
        } else {
            i2 = 0;
        }
        znVar.setCacheType(i2);
        znVar.setEmojiColor(ord.u0(ord.xi, hw4Var.K0));
        addView(znVar, tzg.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        zn znVar2 = new zn(context);
        this.e = znVar2;
        qsd.X(znVar2, i5, null);
        znVar2.setTextSize(1, 14.0f);
        znVar2.setLines(2);
        znVar2.setGravity(17);
        znVar2.setLineSpacing(0.0f, 1.15f);
        addView(znVar2, tzg.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        int i;
        String str;
        int i2;
        hw4 hw4Var = this.f;
        ArrayList arrayList = hw4Var.a2;
        boolean z = hw4Var.V1;
        CharSequence charSequence = this.b;
        zn znVar = this.e;
        if (z) {
            znVar.setText(an.W2(qo6.V(null, null, 2131750555, charSequence)));
        } else if (this.a) {
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            fw4 fw4Var = this.c;
            hp hpVar = fw4Var.I;
            if (i > 0) {
                str = ayb.i(i, "+");
            } else {
                str = "";
            }
            hpVar.t(str, false, true);
            fw4Var.invalidate();
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList != null) {
                    i2 = arrayList.size();
                } else {
                    i2 = 0;
                }
                znVar.setText(an.W2(qo6.F("FolderLinkSubtitleChats", i2, charSequence)));
                return;
            }
            znVar.setText(an.W2(qo6.V(null, null, 2131750559, charSequence)));
        } else if (arrayList != null && !arrayList.isEmpty()) {
            znVar.setText(an.W2(qo6.V(null, null, 2131750560, charSequence)));
        } else {
            znVar.setText(an.W2(qo6.V(null, null, 2131750559, charSequence)));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(172.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            zn znVar = this.d;
            if (znVar != null) {
                int i = ord.xi;
                hw4 hw4Var = this.f;
                int i2 = hw4.z2;
                znVar.setEmojiColor(ord.u0(i, hw4Var.K0));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
