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
public final class iv4 extends FrameLayout implements c6c {
    public final boolean a;
    public final CharSequence b;
    public final hv4 c;
    public final bn d;
    public final bn e;
    public final jv4 f;

    public iv4(jv4 jv4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        CharSequence spannableStringBuilder;
        int i;
        int i2;
        this.f = jv4Var;
        this.a = z;
        String M0 = on6.M0(2131750605, null);
        String M02 = on6.M0(2131750604, null);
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
        int i3 = j6c.ni;
        textPaint.setColor(j6c.p1(0.8f, j6c.v0(null, i3, false)));
        le9.p(textPaint, cm.M(15.33f));
        int i4 = j6c.i6;
        textPaint2.setColor(j6c.v0(null, i4, false));
        le9.p(textPaint2, cm.M(17.0f));
        paint.setColor(j6c.v0(null, j6c.Ci, false));
        jo joVar = new jo(false, true, true);
        view.I = joVar;
        joVar.n(0.3f, 250L, i83.h);
        joVar.setCallback(view);
        joVar.w(cm.M(11.66f));
        joVar.u(j6c.v0(null, j6c.X5, false));
        joVar.x(cm.o());
        joVar.b = 1;
        int p1 = j6c.p1(0.8f, j6c.v0(null, i3, false));
        int v0 = j6c.v0(null, i4, false);
        y2c y2cVar = new y2c(hv4.a(M0), 15.33f, cm.o());
        y2cVar.q(view);
        y2cVar.a.setColor(p1);
        view.f = y2cVar;
        CharSequence a = hv4.a(spannableStringBuilder);
        y2c y2cVar2 = new y2c(a, 15.33f, cm.o());
        y2cVar2.q(view);
        TextPaint textPaint3 = y2cVar2.a;
        textPaint3.setColor(v0);
        view.h = y2cVar2;
        y2cVar2.p(ug7.H5(m14.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        if (z2) {
            i = 26;
        } else {
            i = 0;
        }
        y2cVar2.n(i);
        y2c y2cVar3 = new y2c(hv4.a(M02), 15.33f, cm.o());
        y2cVar3.q(view);
        y2cVar3.a.setColor(p1);
        view.n = y2cVar3;
        float M = cm.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = cm.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, cm.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        view.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, cm.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        view.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = view;
        addView((View) view, zdf.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        bn bnVar = new bn(context);
        this.d = bnVar;
        int i5 = j6c.A6;
        m7c.X(bnVar, i5, null);
        bnVar.setTextSize(1, 20.0f);
        bnVar.setTypeface(cm.o());
        bnVar.setGravity(17);
        bnVar.setLineSpacing(cm.M(-1.0f), 1.0f);
        CharSequence n = m14.n(new SpannableStringBuilder(charSequence), bnVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = ug7.I5(n, arrayList, bnVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        bnVar.setText(jv4Var.E0());
        if (z2) {
            i2 = 26;
        } else {
            i2 = 0;
        }
        bnVar.setCacheType(i2);
        bnVar.setEmojiColor(j6c.u0(j6c.xi, jv4Var.K0));
        addView(bnVar, zdf.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        bn bnVar2 = new bn(context);
        this.e = bnVar2;
        m7c.X(bnVar2, i5, null);
        bnVar2.setTextSize(1, 14.0f);
        bnVar2.setLines(2);
        bnVar2.setGravity(17);
        bnVar2.setLineSpacing(0.0f, 1.15f);
        addView(bnVar2, zdf.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        int i;
        String str;
        int i2;
        jv4 jv4Var = this.f;
        ArrayList arrayList = jv4Var.a2;
        boolean z = jv4Var.V1;
        CharSequence charSequence = this.b;
        bn bnVar = this.e;
        if (z) {
            bnVar.setText(cm.U2(on6.V(null, null, 2131750591, charSequence)));
        } else if (this.a) {
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            hv4 hv4Var = this.c;
            jo joVar = hv4Var.I;
            if (i > 0) {
                str = le9.l(i, "+");
            } else {
                str = "";
            }
            joVar.t(str, false, true);
            hv4Var.invalidate();
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList != null) {
                    i2 = arrayList.size();
                } else {
                    i2 = 0;
                }
                bnVar.setText(cm.U2(on6.F("FolderLinkSubtitleChats", i2, charSequence)));
                return;
            }
            bnVar.setText(cm.U2(on6.V(null, null, 2131750595, charSequence)));
        } else if (arrayList != null && !arrayList.isEmpty()) {
            bnVar.setText(cm.U2(on6.V(null, null, 2131750596, charSequence)));
        } else {
            bnVar.setText(cm.U2(on6.V(null, null, 2131750595, charSequence)));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(172.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            bn bnVar = this.d;
            if (bnVar != null) {
                int i = j6c.xi;
                jv4 jv4Var = this.f;
                int i2 = jv4.z2;
                bnVar.setEmojiColor(j6c.u0(i, jv4Var.K0));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
