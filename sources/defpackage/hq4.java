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
public final class hq4 extends FrameLayout implements ptb {
    public final boolean a;
    public final CharSequence b;
    public final gq4 c;
    public final nm d;
    public final nm e;
    public final iq4 f;

    public hq4(iq4 iq4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        CharSequence spannableStringBuilder;
        int i;
        int i2;
        this.f = iq4Var;
        this.a = z;
        String M0 = pf6.M0(2131750603, null);
        String M02 = pf6.M0(2131750602, null);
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
        int i3 = xtb.vi;
        textPaint.setColor(xtb.p1(0.8f, xtb.w0(null, i3, false)));
        dn9.p(textPaint, ol.M(15.33f));
        int i4 = xtb.o6;
        textPaint2.setColor(xtb.w0(null, i4, false));
        dn9.p(textPaint2, ol.M(17.0f));
        paint.setColor(xtb.w0(null, xtb.Ki, false));
        tn tnVar = new tn(false, true, true);
        view.F = tnVar;
        tnVar.n(0.3f, 250L, j63.h);
        tnVar.setCallback(view);
        tnVar.w(ol.M(11.66f));
        tnVar.u(xtb.w0(null, xtb.d6, false));
        tnVar.x(ol.o());
        tnVar.b = 1;
        int p1 = xtb.p1(0.8f, xtb.w0(null, i3, false));
        int w0 = xtb.w0(null, i4, false);
        nqb nqbVar = new nqb(gq4.a(M0), 15.33f, ol.o());
        nqbVar.q(view);
        nqbVar.a.setColor(p1);
        view.f = nqbVar;
        CharSequence a = gq4.a(spannableStringBuilder);
        nqb nqbVar2 = new nqb(a, 15.33f, ol.o());
        nqbVar2.q(view);
        TextPaint textPaint3 = nqbVar2.a;
        textPaint3.setColor(w0);
        view.h = nqbVar2;
        nqbVar2.p(t87.B5(sx3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        if (z2) {
            i = 26;
        } else {
            i = 0;
        }
        nqbVar2.n(i);
        nqb nqbVar3 = new nqb(gq4.a(M02), 15.33f, ol.o());
        nqbVar3.q(view);
        nqbVar3.a.setColor(p1);
        view.n = nqbVar3;
        float M = ol.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = ol.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, ol.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        view.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, ol.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        view.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = view;
        addView((View) view, tye.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        nm nmVar = new nm(context);
        this.d = nmVar;
        int i5 = xtb.G6;
        vub.X(nmVar, i5, null);
        nmVar.setTextSize(1, 20.0f);
        nmVar.setTypeface(ol.o());
        nmVar.setGravity(17);
        nmVar.setLineSpacing(ol.M(-1.0f), 1.0f);
        CharSequence n = sx3.n(new SpannableStringBuilder(charSequence), nmVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = t87.C5(n, arrayList, nmVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        nmVar.setText(iq4Var.E0());
        if (z2) {
            i2 = 26;
        } else {
            i2 = 0;
        }
        nmVar.setCacheType(i2);
        nmVar.setEmojiColor(xtb.v0(xtb.Fi, iq4Var.H0));
        addView(nmVar, tye.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        nm nmVar2 = new nm(context);
        this.e = nmVar2;
        vub.X(nmVar2, i5, null);
        nmVar2.setTextSize(1, 14.0f);
        nmVar2.setLines(2);
        nmVar2.setGravity(17);
        nmVar2.setLineSpacing(0.0f, 1.15f);
        addView(nmVar2, tye.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        int i;
        String str;
        int i2;
        iq4 iq4Var = this.f;
        ArrayList arrayList = iq4Var.X1;
        boolean z = iq4Var.S1;
        CharSequence charSequence = this.b;
        nm nmVar = this.e;
        if (z) {
            nmVar.setText(ol.S2(pf6.V(null, null, 2131750589, charSequence)));
        } else if (this.a) {
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            gq4 gq4Var = this.c;
            tn tnVar = gq4Var.F;
            if (i > 0) {
                str = dn9.k(i, "+");
            } else {
                str = "";
            }
            tnVar.t(str, false, true);
            gq4Var.invalidate();
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList != null) {
                    i2 = arrayList.size();
                } else {
                    i2 = 0;
                }
                nmVar.setText(ol.S2(pf6.F("FolderLinkSubtitleChats", i2, charSequence)));
                return;
            }
            nmVar.setText(ol.S2(pf6.V(null, null, 2131750593, charSequence)));
        } else if (arrayList != null && !arrayList.isEmpty()) {
            nmVar.setText(ol.S2(pf6.V(null, null, 2131750594, charSequence)));
        } else {
            nmVar.setText(ol.S2(pf6.V(null, null, 2131750593, charSequence)));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(172.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            nm nmVar = this.d;
            if (nmVar != null) {
                int i = xtb.Fi;
                iq4 iq4Var = this.f;
                int i2 = iq4.w2;
                nmVar.setEmojiColor(xtb.v0(i, iq4Var.H0));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
