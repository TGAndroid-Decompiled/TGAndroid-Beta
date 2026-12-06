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
public final class sq4 extends FrameLayout implements kvb {
    public final boolean a;
    public final CharSequence b;
    public final rq4 c;
    public final tm d;
    public final tm e;
    public final tq4 f;

    public sq4(tq4 tq4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        CharSequence spannableStringBuilder;
        int i;
        int i2;
        this.f = tq4Var;
        this.a = z;
        String M0 = fg6.M0(2131750604, null);
        String M02 = fg6.M0(2131750603, null);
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
        int i3 = svb.ti;
        textPaint.setColor(svb.r1(0.8f, svb.x0(null, i3, false)));
        to9.p(textPaint, ul.M(15.33f));
        int i4 = svb.o6;
        textPaint2.setColor(svb.x0(null, i4, false));
        to9.p(textPaint2, ul.M(17.0f));
        paint.setColor(svb.x0(null, svb.Ii, false));
        zn znVar = new zn(false, true, true);
        view.F = znVar;
        znVar.n(0.3f, 250L, n63.h);
        znVar.setCallback(view);
        znVar.w(ul.M(11.66f));
        znVar.u(svb.x0(null, svb.d6, false));
        znVar.x(ul.o());
        znVar.b = 1;
        int r1 = svb.r1(0.8f, svb.x0(null, i3, false));
        int x0 = svb.x0(null, i4, false);
        hsb hsbVar = new hsb(rq4.a(M0), 15.33f, ul.o());
        hsbVar.q(view);
        hsbVar.a.setColor(r1);
        view.f = hsbVar;
        CharSequence a = rq4.a(spannableStringBuilder);
        hsb hsbVar2 = new hsb(a, 15.33f, ul.o());
        hsbVar2.q(view);
        TextPaint textPaint3 = hsbVar2.a;
        textPaint3.setColor(x0);
        view.h = hsbVar2;
        hsbVar2.p(k97.C5(yx3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        if (z2) {
            i = 26;
        } else {
            i = 0;
        }
        hsbVar2.n(i);
        hsb hsbVar3 = new hsb(rq4.a(M02), 15.33f, ul.o());
        hsbVar3.q(view);
        hsbVar3.a.setColor(r1);
        view.n = hsbVar3;
        float M = ul.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = ul.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, ul.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        view.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, ul.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        view.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = view;
        addView((View) view, n0f.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        tm tmVar = new tm(context);
        this.d = tmVar;
        int i5 = svb.G6;
        qwb.X(tmVar, i5, null);
        tmVar.setTextSize(1, 20.0f);
        tmVar.setTypeface(ul.o());
        tmVar.setGravity(17);
        tmVar.setLineSpacing(ul.M(-1.0f), 1.0f);
        CharSequence n = yx3.n(new SpannableStringBuilder(charSequence), tmVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = k97.D5(n, arrayList, tmVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        tmVar.setText(tq4Var.E0());
        if (z2) {
            i2 = 26;
        } else {
            i2 = 0;
        }
        tmVar.setCacheType(i2);
        tmVar.setEmojiColor(svb.w0(svb.Di, tq4Var.H0));
        addView(tmVar, n0f.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        tm tmVar2 = new tm(context);
        this.e = tmVar2;
        qwb.X(tmVar2, i5, null);
        tmVar2.setTextSize(1, 14.0f);
        tmVar2.setLines(2);
        tmVar2.setGravity(17);
        tmVar2.setLineSpacing(0.0f, 1.15f);
        addView(tmVar2, n0f.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        int i;
        String str;
        int i2;
        tq4 tq4Var = this.f;
        ArrayList arrayList = tq4Var.X1;
        boolean z = tq4Var.S1;
        CharSequence charSequence = this.b;
        tm tmVar = this.e;
        if (z) {
            tmVar.setText(ul.T2(fg6.V(null, null, 2131750590, charSequence)));
        } else if (this.a) {
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            rq4 rq4Var = this.c;
            zn znVar = rq4Var.F;
            if (i > 0) {
                str = to9.k(i, "+");
            } else {
                str = "";
            }
            znVar.t(str, false, true);
            rq4Var.invalidate();
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList != null) {
                    i2 = arrayList.size();
                } else {
                    i2 = 0;
                }
                tmVar.setText(ul.T2(fg6.F("FolderLinkSubtitleChats", i2, charSequence)));
                return;
            }
            tmVar.setText(ul.T2(fg6.V(null, null, 2131750594, charSequence)));
        } else if (arrayList != null && !arrayList.isEmpty()) {
            tmVar.setText(ul.T2(fg6.V(null, null, 2131750595, charSequence)));
        } else {
            tmVar.setText(ul.T2(fg6.V(null, null, 2131750594, charSequence)));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(172.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            tm tmVar = this.d;
            if (tmVar != null) {
                int i = svb.Di;
                tq4 tq4Var = this.f;
                int i2 = tq4.w2;
                tmVar.setEmojiColor(svb.w0(i, tq4Var.H0));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
