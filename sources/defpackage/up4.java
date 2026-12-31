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
public final class up4 extends FrameLayout implements tue {
    public final boolean a;
    public final CharSequence b;
    public final tp4 c;
    public final on d;
    public final on e;
    public final vp4 f;

    public up4(vp4 vp4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        CharSequence spannableStringBuilder;
        int i;
        int i2;
        this.f = vp4Var;
        this.a = z;
        String M0 = rf6.M0(2131750569, null);
        String M02 = rf6.M0(2131750568, null);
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
        int i3 = ave.ni;
        textPaint.setColor(ave.q1(0.8f, ave.v0(null, i3, false)));
        dd8.n(textPaint, pm.M(15.33f));
        int i4 = ave.i6;
        textPaint2.setColor(ave.v0(null, i4, false));
        dd8.n(textPaint2, pm.M(17.0f));
        paint.setColor(ave.v0(null, ave.Ci, false));
        wo woVar = new wo(false, true, true);
        view.I = woVar;
        woVar.n(0.3f, 250L, t43.h);
        woVar.setCallback(view);
        woVar.w(pm.M(11.66f));
        woVar.u(ave.v0(null, ave.X5, false));
        woVar.x(pm.o());
        woVar.b = 1;
        int q1 = ave.q1(0.8f, ave.v0(null, i3, false));
        int v0 = ave.v0(null, i4, false);
        ore oreVar = new ore(tp4.a(M0), 15.33f, pm.o());
        oreVar.q(view);
        oreVar.a.setColor(q1);
        view.f = oreVar;
        CharSequence a = tp4.a(spannableStringBuilder);
        ore oreVar2 = new ore(a, 15.33f, pm.o());
        oreVar2.q(view);
        TextPaint textPaint3 = oreVar2.a;
        textPaint3.setColor(v0);
        view.h = oreVar2;
        oreVar2.p(z77.Q5(wx3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        if (z2) {
            i = 26;
        } else {
            i = 0;
        }
        oreVar2.n(i);
        ore oreVar3 = new ore(tp4.a(M02), 15.33f, pm.o());
        oreVar3.q(view);
        oreVar3.a.setColor(q1);
        view.n = oreVar3;
        float M = pm.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = pm.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, pm.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        view.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, pm.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        view.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = view;
        addView((View) view, g2i.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        on onVar = new on(context);
        this.d = onVar;
        int i5 = ave.A6;
        bwe.X(onVar, i5, null);
        onVar.setTextSize(1, 20.0f);
        onVar.setTypeface(pm.o());
        onVar.setGravity(17);
        onVar.setLineSpacing(pm.M(-1.0f), 1.0f);
        CharSequence n = wx3.n(new SpannableStringBuilder(charSequence), onVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = z77.R5(n, arrayList, onVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        onVar.setText(vp4Var.E0());
        if (z2) {
            i2 = 26;
        } else {
            i2 = 0;
        }
        onVar.setCacheType(i2);
        onVar.setEmojiColor(ave.u0(ave.xi, vp4Var.K0));
        addView(onVar, g2i.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        on onVar2 = new on(context);
        this.e = onVar2;
        bwe.X(onVar2, i5, null);
        onVar2.setTextSize(1, 14.0f);
        onVar2.setLines(2);
        onVar2.setGravity(17);
        onVar2.setLineSpacing(0.0f, 1.15f);
        addView(onVar2, g2i.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        int i;
        String str;
        int i2;
        vp4 vp4Var = this.f;
        ArrayList arrayList = vp4Var.a2;
        boolean z = vp4Var.V1;
        CharSequence charSequence = this.b;
        on onVar = this.e;
        if (z) {
            onVar.setText(pm.W2(rf6.V(null, null, 2131750555, charSequence)));
        } else if (this.a) {
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            tp4 tp4Var = this.c;
            wo woVar = tp4Var.I;
            if (i > 0) {
                str = loa.k(i, "+");
            } else {
                str = "";
            }
            woVar.t(str, false, true);
            tp4Var.invalidate();
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList != null) {
                    i2 = arrayList.size();
                } else {
                    i2 = 0;
                }
                onVar.setText(pm.W2(rf6.F("FolderLinkSubtitleChats", i2, charSequence)));
                return;
            }
            onVar.setText(pm.W2(rf6.V(null, null, 2131750559, charSequence)));
        } else if (arrayList != null && !arrayList.isEmpty()) {
            onVar.setText(pm.W2(rf6.V(null, null, 2131750560, charSequence)));
        } else {
            onVar.setText(pm.W2(rf6.V(null, null, 2131750559, charSequence)));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(172.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            on onVar = this.d;
            if (onVar != null) {
                int i = ave.xi;
                vp4 vp4Var = this.f;
                int i2 = vp4.z2;
                onVar.setEmojiColor(ave.u0(i, vp4Var.K0));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
