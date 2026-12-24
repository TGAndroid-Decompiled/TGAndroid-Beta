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
public final class lr4 extends FrameLayout implements h0c {
    public final boolean a;
    public final CharSequence b;
    public final kr4 c;
    public final an d;
    public final an e;
    public final mr4 f;

    public lr4(mr4 mr4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        CharSequence spannableStringBuilder;
        int i;
        int i2;
        this.f = mr4Var;
        this.a = z;
        String M0 = wi6.M0(2131750602, null);
        String M02 = wi6.M0(2131750601, null);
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
        int i3 = p0c.ni;
        textPaint.setColor(p0c.p1(0.8f, p0c.v0(null, i3, false)));
        nu9.p(textPaint, bm.M(15.33f));
        int i4 = p0c.i6;
        textPaint2.setColor(p0c.v0(null, i4, false));
        nu9.p(textPaint2, bm.M(17.0f));
        paint.setColor(p0c.v0(null, p0c.Ci, false));
        io ioVar = new io(false, true, true);
        view.F = ioVar;
        ioVar.n(0.3f, 250L, a73.h);
        ioVar.setCallback(view);
        ioVar.w(bm.M(11.66f));
        ioVar.u(p0c.v0(null, p0c.X5, false));
        ioVar.x(bm.o());
        ioVar.b = 1;
        int p1 = p0c.p1(0.8f, p0c.v0(null, i3, false));
        int v0 = p0c.v0(null, i4, false);
        dxb dxbVar = new dxb(kr4.a(M0), 15.33f, bm.o());
        dxbVar.q(view);
        dxbVar.a.setColor(p1);
        view.f = dxbVar;
        CharSequence a = kr4.a(spannableStringBuilder);
        dxb dxbVar2 = new dxb(a, 15.33f, bm.o());
        dxbVar2.q(view);
        TextPaint textPaint3 = dxbVar2.a;
        textPaint3.setColor(v0);
        view.h = dxbVar2;
        dxbVar2.p(fc7.M5(sy3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        if (z2) {
            i = 26;
        } else {
            i = 0;
        }
        dxbVar2.n(i);
        dxb dxbVar3 = new dxb(kr4.a(M02), 15.33f, bm.o());
        dxbVar3.q(view);
        dxbVar3.a.setColor(p1);
        view.n = dxbVar3;
        float M = bm.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = bm.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, bm.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        view.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, bm.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        view.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = view;
        addView((View) view, n6f.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        an anVar = new an(context);
        this.d = anVar;
        int i5 = p0c.A6;
        r1c.X(anVar, i5, null);
        anVar.setTextSize(1, 20.0f);
        anVar.setTypeface(bm.o());
        anVar.setGravity(17);
        anVar.setLineSpacing(bm.M(-1.0f), 1.0f);
        CharSequence n = sy3.n(new SpannableStringBuilder(charSequence), anVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = fc7.N5(n, arrayList, anVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        anVar.setText(mr4Var.F0());
        if (z2) {
            i2 = 26;
        } else {
            i2 = 0;
        }
        anVar.setCacheType(i2);
        anVar.setEmojiColor(p0c.u0(p0c.xi, mr4Var.H0));
        addView(anVar, n6f.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        an anVar2 = new an(context);
        this.e = anVar2;
        r1c.X(anVar2, i5, null);
        anVar2.setTextSize(1, 14.0f);
        anVar2.setLines(2);
        anVar2.setGravity(17);
        anVar2.setLineSpacing(0.0f, 1.15f);
        addView(anVar2, n6f.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        int i;
        String str;
        int i2;
        mr4 mr4Var = this.f;
        ArrayList arrayList = mr4Var.X1;
        boolean z = mr4Var.S1;
        CharSequence charSequence = this.b;
        an anVar = this.e;
        if (z) {
            anVar.setText(bm.V2(wi6.V(null, null, 2131750588, charSequence)));
        } else if (this.a) {
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            kr4 kr4Var = this.c;
            io ioVar = kr4Var.F;
            if (i > 0) {
                str = nu9.k(i, "+");
            } else {
                str = "";
            }
            ioVar.t(str, false, true);
            kr4Var.invalidate();
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList != null) {
                    i2 = arrayList.size();
                } else {
                    i2 = 0;
                }
                anVar.setText(bm.V2(wi6.F("FolderLinkSubtitleChats", i2, charSequence)));
                return;
            }
            anVar.setText(bm.V2(wi6.V(null, null, 2131750592, charSequence)));
        } else if (arrayList != null && !arrayList.isEmpty()) {
            anVar.setText(bm.V2(wi6.V(null, null, 2131750593, charSequence)));
        } else {
            anVar.setText(bm.V2(wi6.V(null, null, 2131750592, charSequence)));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(172.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            an anVar = this.d;
            if (anVar != null) {
                int i = p0c.xi;
                mr4 mr4Var = this.f;
                int i2 = mr4.w2;
                anVar.setEmojiColor(p0c.u0(i, mr4Var.H0));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
