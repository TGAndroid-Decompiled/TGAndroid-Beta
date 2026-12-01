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
public final class op4 extends FrameLayout implements vsb {
    public final boolean a;
    public final CharSequence b;
    public final np4 c;
    public final fm d;
    public final fm e;
    public final pp4 f;

    public op4(pp4 pp4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        CharSequence spannableStringBuilder;
        int i;
        int i2;
        this.f = pp4Var;
        this.a = z;
        String M0 = ve6.M0(2131750603, null);
        String M02 = ve6.M0(2131750602, null);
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
        int i3 = ctb.vi;
        textPaint.setColor(ctb.p1(0.8f, ctb.w0(null, i3, false)));
        mm9.o(textPaint, gl.M(15.33f));
        int i4 = ctb.o6;
        textPaint2.setColor(ctb.w0(null, i4, false));
        mm9.o(textPaint2, gl.M(17.0f));
        paint.setColor(ctb.w0(null, ctb.Ki, false));
        gn gnVar = new gn(false, true, true);
        view.F = gnVar;
        gnVar.n(0.3f, 250L, q53.h);
        gnVar.setCallback(view);
        gnVar.w(gl.M(11.66f));
        gnVar.u(ctb.w0(null, ctb.d6, false));
        gnVar.x(gl.o());
        gnVar.b = 1;
        int p1 = ctb.p1(0.8f, ctb.w0(null, i3, false));
        int w0 = ctb.w0(null, i4, false);
        spb spbVar = new spb(np4.a(M0), 15.33f, gl.o());
        spbVar.q(view);
        spbVar.a.setColor(p1);
        view.f = spbVar;
        CharSequence a = np4.a(spannableStringBuilder);
        spb spbVar2 = new spb(a, 15.33f, gl.o());
        spbVar2.q(view);
        TextPaint textPaint3 = spbVar2.a;
        textPaint3.setColor(w0);
        view.h = spbVar2;
        spbVar2.p(a87.A5(zw3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        if (z2) {
            i = 26;
        } else {
            i = 0;
        }
        spbVar2.n(i);
        spb spbVar3 = new spb(np4.a(M02), 15.33f, gl.o());
        spbVar3.q(view);
        spbVar3.a.setColor(p1);
        view.n = spbVar3;
        float M = gl.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = gl.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, gl.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        view.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, gl.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        view.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = view;
        addView((View) view, uxe.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        fm fmVar = new fm(context);
        this.d = fmVar;
        int i5 = ctb.G6;
        aub.X(fmVar, i5, null);
        fmVar.setTextSize(1, 20.0f);
        fmVar.setTypeface(gl.o());
        fmVar.setGravity(17);
        fmVar.setLineSpacing(gl.M(-1.0f), 1.0f);
        CharSequence n = zw3.n(new SpannableStringBuilder(charSequence), fmVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = a87.B5(n, arrayList, fmVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        fmVar.setText(pp4Var.E0());
        if (z2) {
            i2 = 26;
        } else {
            i2 = 0;
        }
        fmVar.setCacheType(i2);
        fmVar.setEmojiColor(ctb.v0(ctb.Fi, pp4Var.H0));
        addView(fmVar, uxe.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        fm fmVar2 = new fm(context);
        this.e = fmVar2;
        aub.X(fmVar2, i5, null);
        fmVar2.setTextSize(1, 14.0f);
        fmVar2.setLines(2);
        fmVar2.setGravity(17);
        fmVar2.setLineSpacing(0.0f, 1.15f);
        addView(fmVar2, uxe.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        int i;
        String str;
        int i2;
        pp4 pp4Var = this.f;
        ArrayList arrayList = pp4Var.X1;
        boolean z = pp4Var.S1;
        CharSequence charSequence = this.b;
        fm fmVar = this.e;
        if (z) {
            fmVar.setText(gl.S2(ve6.V(null, null, 2131750589, charSequence)));
        } else if (this.a) {
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            np4 np4Var = this.c;
            gn gnVar = np4Var.F;
            if (i > 0) {
                str = mm9.j(i, "+");
            } else {
                str = "";
            }
            gnVar.t(str, false, true);
            np4Var.invalidate();
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList != null) {
                    i2 = arrayList.size();
                } else {
                    i2 = 0;
                }
                fmVar.setText(gl.S2(ve6.F("FolderLinkSubtitleChats", i2, charSequence)));
                return;
            }
            fmVar.setText(gl.S2(ve6.V(null, null, 2131750593, charSequence)));
        } else if (arrayList != null && !arrayList.isEmpty()) {
            fmVar.setText(gl.S2(ve6.V(null, null, 2131750594, charSequence)));
        } else {
            fmVar.setText(gl.S2(ve6.V(null, null, 2131750593, charSequence)));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(172.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            fm fmVar = this.d;
            if (fmVar != null) {
                int i = ctb.Fi;
                pp4 pp4Var = this.f;
                int i2 = pp4.w2;
                fmVar.setEmojiColor(ctb.v0(i, pp4Var.H0));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
