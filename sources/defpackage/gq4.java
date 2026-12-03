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
public final class gq4 extends FrameLayout implements otb {
    public final boolean a;
    public final CharSequence b;
    public final fq4 c;
    public final nm d;
    public final nm e;
    public final hq4 f;

    public gq4(hq4 hq4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        CharSequence spannableStringBuilder;
        int i;
        int i2;
        this.f = hq4Var;
        this.a = z;
        String M0 = of6.M0(2131750603, null);
        String M02 = of6.M0(2131750602, null);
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
        int i3 = wtb.vi;
        textPaint.setColor(wtb.p1(0.8f, wtb.w0(null, i3, false)));
        cn9.p(textPaint, ol.M(15.33f));
        int i4 = wtb.o6;
        textPaint2.setColor(wtb.w0(null, i4, false));
        cn9.p(textPaint2, ol.M(17.0f));
        paint.setColor(wtb.w0(null, wtb.Ki, false));
        tn tnVar = new tn(false, true, true);
        view.F = tnVar;
        tnVar.n(0.3f, 250L, j63.h);
        tnVar.setCallback(view);
        tnVar.w(ol.M(11.66f));
        tnVar.u(wtb.w0(null, wtb.d6, false));
        tnVar.x(ol.o());
        tnVar.b = 1;
        int p1 = wtb.p1(0.8f, wtb.w0(null, i3, false));
        int w0 = wtb.w0(null, i4, false);
        mqb mqbVar = new mqb(fq4.a(M0), 15.33f, ol.o());
        mqbVar.q(view);
        mqbVar.a.setColor(p1);
        view.f = mqbVar;
        CharSequence a = fq4.a(spannableStringBuilder);
        mqb mqbVar2 = new mqb(a, 15.33f, ol.o());
        mqbVar2.q(view);
        TextPaint textPaint3 = mqbVar2.a;
        textPaint3.setColor(w0);
        view.h = mqbVar2;
        mqbVar2.p(s87.B5(sx3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        if (z2) {
            i = 26;
        } else {
            i = 0;
        }
        mqbVar2.n(i);
        mqb mqbVar3 = new mqb(fq4.a(M02), 15.33f, ol.o());
        mqbVar3.q(view);
        mqbVar3.a.setColor(p1);
        view.n = mqbVar3;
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
        addView((View) view, sye.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        nm nmVar = new nm(context);
        this.d = nmVar;
        int i5 = wtb.G6;
        uub.X(nmVar, i5, null);
        nmVar.setTextSize(1, 20.0f);
        nmVar.setTypeface(ol.o());
        nmVar.setGravity(17);
        nmVar.setLineSpacing(ol.M(-1.0f), 1.0f);
        CharSequence n = sx3.n(new SpannableStringBuilder(charSequence), nmVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = s87.C5(n, arrayList, nmVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        nmVar.setText(hq4Var.E0());
        if (z2) {
            i2 = 26;
        } else {
            i2 = 0;
        }
        nmVar.setCacheType(i2);
        nmVar.setEmojiColor(wtb.v0(wtb.Fi, hq4Var.H0));
        addView(nmVar, sye.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        nm nmVar2 = new nm(context);
        this.e = nmVar2;
        uub.X(nmVar2, i5, null);
        nmVar2.setTextSize(1, 14.0f);
        nmVar2.setLines(2);
        nmVar2.setGravity(17);
        nmVar2.setLineSpacing(0.0f, 1.15f);
        addView(nmVar2, sye.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        int i;
        String str;
        int i2;
        hq4 hq4Var = this.f;
        ArrayList arrayList = hq4Var.X1;
        boolean z = hq4Var.S1;
        CharSequence charSequence = this.b;
        nm nmVar = this.e;
        if (z) {
            nmVar.setText(ol.S2(of6.V(null, null, 2131750589, charSequence)));
        } else if (this.a) {
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            fq4 fq4Var = this.c;
            tn tnVar = fq4Var.F;
            if (i > 0) {
                str = cn9.k(i, "+");
            } else {
                str = "";
            }
            tnVar.t(str, false, true);
            fq4Var.invalidate();
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList != null) {
                    i2 = arrayList.size();
                } else {
                    i2 = 0;
                }
                nmVar.setText(ol.S2(of6.F("FolderLinkSubtitleChats", i2, charSequence)));
                return;
            }
            nmVar.setText(ol.S2(of6.V(null, null, 2131750593, charSequence)));
        } else if (arrayList != null && !arrayList.isEmpty()) {
            nmVar.setText(ol.S2(of6.V(null, null, 2131750594, charSequence)));
        } else {
            nmVar.setText(ol.S2(of6.V(null, null, 2131750593, charSequence)));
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
                int i = wtb.Fi;
                hq4 hq4Var = this.f;
                int i2 = hq4.w2;
                nmVar.setEmojiColor(wtb.v0(i, hq4Var.H0));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
