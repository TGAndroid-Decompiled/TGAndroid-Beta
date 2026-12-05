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
public final class qq4 extends FrameLayout implements evb {
    public final boolean a;
    public final CharSequence b;
    public final pq4 c;
    public final om d;
    public final om e;
    public final rq4 f;

    public qq4(rq4 rq4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        CharSequence spannableStringBuilder;
        int i;
        int i2;
        this.f = rq4Var;
        this.a = z;
        String M0 = ag6.M0(2131750603, null);
        String M02 = ag6.M0(2131750602, null);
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
        int i3 = lvb.vi;
        textPaint.setColor(lvb.p1(0.8f, lvb.w0(null, i3, false)));
        io9.o(textPaint, pl.M(15.33f));
        int i4 = lvb.o6;
        textPaint2.setColor(lvb.w0(null, i4, false));
        io9.o(textPaint2, pl.M(17.0f));
        paint.setColor(lvb.w0(null, lvb.Ki, false));
        un unVar = new un(false, true, true);
        view.F = unVar;
        unVar.n(0.3f, 250L, j63.h);
        unVar.setCallback(view);
        unVar.w(pl.M(11.66f));
        unVar.u(lvb.w0(null, lvb.d6, false));
        unVar.x(pl.o());
        unVar.b = 1;
        int p1 = lvb.p1(0.8f, lvb.w0(null, i3, false));
        int w0 = lvb.w0(null, i4, false);
        asb asbVar = new asb(pq4.a(M0), 15.33f, pl.o());
        asbVar.q(view);
        asbVar.a.setColor(p1);
        view.f = asbVar;
        CharSequence a = pq4.a(spannableStringBuilder);
        asb asbVar2 = new asb(a, 15.33f, pl.o());
        asbVar2.q(view);
        TextPaint textPaint3 = asbVar2.a;
        textPaint3.setColor(w0);
        view.h = asbVar2;
        asbVar2.p(e97.C5(ux3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        if (z2) {
            i = 26;
        } else {
            i = 0;
        }
        asbVar2.n(i);
        asb asbVar3 = new asb(pq4.a(M02), 15.33f, pl.o());
        asbVar3.q(view);
        asbVar3.a.setColor(p1);
        view.n = asbVar3;
        float M = pl.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = pl.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, pl.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        view.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, pl.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        view.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = view;
        addView((View) view, j0f.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        om omVar = new om(context);
        this.d = omVar;
        int i5 = lvb.G6;
        jwb.X(omVar, i5, null);
        omVar.setTextSize(1, 20.0f);
        omVar.setTypeface(pl.o());
        omVar.setGravity(17);
        omVar.setLineSpacing(pl.M(-1.0f), 1.0f);
        CharSequence n = ux3.n(new SpannableStringBuilder(charSequence), omVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = e97.D5(n, arrayList, omVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        omVar.setText(rq4Var.E0());
        if (z2) {
            i2 = 26;
        } else {
            i2 = 0;
        }
        omVar.setCacheType(i2);
        omVar.setEmojiColor(lvb.v0(lvb.Fi, rq4Var.H0));
        addView(omVar, j0f.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        om omVar2 = new om(context);
        this.e = omVar2;
        jwb.X(omVar2, i5, null);
        omVar2.setTextSize(1, 14.0f);
        omVar2.setLines(2);
        omVar2.setGravity(17);
        omVar2.setLineSpacing(0.0f, 1.15f);
        addView(omVar2, j0f.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        int i;
        String str;
        int i2;
        rq4 rq4Var = this.f;
        ArrayList arrayList = rq4Var.X1;
        boolean z = rq4Var.S1;
        CharSequence charSequence = this.b;
        om omVar = this.e;
        if (z) {
            omVar.setText(pl.T2(ag6.V(null, null, 2131750589, charSequence)));
        } else if (this.a) {
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            pq4 pq4Var = this.c;
            un unVar = pq4Var.F;
            if (i > 0) {
                str = io9.j(i, "+");
            } else {
                str = "";
            }
            unVar.t(str, false, true);
            pq4Var.invalidate();
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList != null) {
                    i2 = arrayList.size();
                } else {
                    i2 = 0;
                }
                omVar.setText(pl.T2(ag6.F("FolderLinkSubtitleChats", i2, charSequence)));
                return;
            }
            omVar.setText(pl.T2(ag6.V(null, null, 2131750593, charSequence)));
        } else if (arrayList != null && !arrayList.isEmpty()) {
            omVar.setText(pl.T2(ag6.V(null, null, 2131750594, charSequence)));
        } else {
            omVar.setText(pl.T2(ag6.V(null, null, 2131750593, charSequence)));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(172.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            om omVar = this.d;
            if (omVar != null) {
                int i = lvb.Fi;
                rq4 rq4Var = this.f;
                int i2 = rq4.w2;
                omVar.setEmojiColor(lvb.v0(i, rq4Var.H0));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
