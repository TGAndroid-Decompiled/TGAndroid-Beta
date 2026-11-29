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
public final class ro4 extends FrameLayout implements tqb {
    public final boolean a;
    public final CharSequence b;
    public final qo4 c;
    public final gn d;
    public final gn e;
    public final so4 f;

    public ro4(so4 so4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        CharSequence spannableStringBuilder;
        int i;
        int i2;
        this.f = so4Var;
        this.a = z;
        String M0 = nd6.M0(2131750579, null);
        String M02 = nd6.M0(2131750578, null);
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
        int i3 = brb.vi;
        textPaint.setColor(brb.p1(0.8f, brb.w0(null, i3, false)));
        mk9.p(textPaint, hm.L(15.33f));
        int i4 = brb.o6;
        textPaint2.setColor(brb.w0(null, i4, false));
        mk9.p(textPaint2, hm.L(17.0f));
        paint.setColor(brb.w0(null, brb.Ki, false));
        io ioVar = new io(false, true, true);
        view.F = ioVar;
        ioVar.n(0.3f, 250L, r53.h);
        ioVar.setCallback(view);
        ioVar.w(hm.L(11.66f));
        ioVar.u(brb.w0(null, brb.d6, false));
        ioVar.x(hm.o());
        ioVar.b = 1;
        int p1 = brb.p1(0.8f, brb.w0(null, i3, false));
        int w0 = brb.w0(null, i4, false);
        qnb qnbVar = new qnb(qo4.a(M0), 15.33f, hm.o());
        qnbVar.q(view);
        qnbVar.a.setColor(p1);
        view.f = qnbVar;
        CharSequence a = qo4.a(spannableStringBuilder);
        qnb qnbVar2 = new qnb(a, 15.33f, hm.o());
        qnbVar2.q(view);
        TextPaint textPaint3 = qnbVar2.a;
        textPaint3.setColor(w0);
        view.h = qnbVar2;
        qnbVar2.p(s67.A5(uw3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        if (z2) {
            i = 26;
        } else {
            i = 0;
        }
        qnbVar2.n(i);
        qnb qnbVar3 = new qnb(qo4.a(M02), 15.33f, hm.o());
        qnbVar3.q(view);
        qnbVar3.a.setColor(p1);
        view.n = qnbVar3;
        float L = hm.L(3.0f);
        fArr[3] = L;
        fArr[2] = L;
        fArr[1] = L;
        fArr[0] = L;
        float L2 = hm.L(1.0f);
        fArr[7] = L2;
        fArr[6] = L2;
        fArr[5] = L2;
        fArr[4] = L2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, hm.L(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        view.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, hm.L(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        view.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = view;
        addView((View) view, dve.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        gn gnVar = new gn(context);
        this.d = gnVar;
        int i5 = brb.G6;
        asb.X(gnVar, i5, null);
        gnVar.setTextSize(1, 20.0f);
        gnVar.setTypeface(hm.o());
        gnVar.setGravity(17);
        gnVar.setLineSpacing(hm.L(-1.0f), 1.0f);
        CharSequence n = uw3.n(new SpannableStringBuilder(charSequence), gnVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = s67.B5(n, arrayList, gnVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        gnVar.setText(so4Var.K0());
        if (z2) {
            i2 = 26;
        } else {
            i2 = 0;
        }
        gnVar.setCacheType(i2);
        gnVar.setEmojiColor(brb.v0(brb.Fi, so4Var.J0));
        addView(gnVar, dve.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        gn gnVar2 = new gn(context);
        this.e = gnVar2;
        asb.X(gnVar2, i5, null);
        gnVar2.setTextSize(1, 14.0f);
        gnVar2.setLines(2);
        gnVar2.setGravity(17);
        gnVar2.setLineSpacing(0.0f, 1.15f);
        addView(gnVar2, dve.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        int i;
        String str;
        int i2;
        so4 so4Var = this.f;
        ArrayList arrayList = so4Var.b2;
        boolean z = so4Var.W1;
        CharSequence charSequence = this.b;
        gn gnVar = this.e;
        if (z) {
            gnVar.setText(hm.R2(nd6.V(null, null, 2131750565, charSequence)));
        } else if (this.a) {
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            qo4 qo4Var = this.c;
            io ioVar = qo4Var.F;
            if (i > 0) {
                str = mk9.k(i, "+");
            } else {
                str = "";
            }
            ioVar.t(str, false, true);
            qo4Var.invalidate();
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList != null) {
                    i2 = arrayList.size();
                } else {
                    i2 = 0;
                }
                gnVar.setText(hm.R2(nd6.F("FolderLinkSubtitleChats", i2, charSequence)));
                return;
            }
            gnVar.setText(hm.R2(nd6.V(null, null, 2131750569, charSequence)));
        } else if (arrayList != null && !arrayList.isEmpty()) {
            gnVar.setText(hm.R2(nd6.V(null, null, 2131750570, charSequence)));
        } else {
            gnVar.setText(hm.R2(nd6.V(null, null, 2131750569, charSequence)));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(172.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            gn gnVar = this.d;
            if (gnVar != null) {
                int i = brb.Fi;
                so4 so4Var = this.f;
                int i2 = so4.A2;
                gnVar.setEmojiColor(brb.v0(i, so4Var.J0));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
