package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextPaint;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class il9 extends FrameLayout {
    public final byte a = 0;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public final Object f;

    public il9(Context context, ijb ijbVar) {
        super(context);
        this.b = -1;
        int i = 0;
        this.c = 0;
        this.f = new icb(this, (byte) 3);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(imageView, -1, -1);
        View view = new View(context);
        view.setBackgroundColor(1677721600);
        addView(view, -1, -1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, pl.M(48.0f), 0, pl.M(48.0f));
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(pl.o());
        textView.setText(ag6.M0(2131744361, null));
        textView.setTextSize(1, 20.0f);
        linearLayout.addView(textView, j0f.o(-2, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextColor(-1761607681);
        textView2.setText(ag6.M0(2131744358, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, j0f.k(68.0f, 8.0f, 68.0f, 36.0f, -2, -2));
        ArrayList arrayList = new ArrayList(4);
        this.d = arrayList;
        arrayList.add(new pdb(context, 2131624229, ag6.M0(2131744365, null), ag6.M0(2131744364, null)));
        arrayList.add(new pdb(context, 2131624231, ag6.M0(2131744360, null), ag6.M0(2131744359, null)));
        arrayList.add(new pdb(context, 2131624228, ag6.M0(2131744367, null), ag6.M0(2131744366, null)));
        arrayList.add(new pdb(context, 2131624230, ag6.M0(2131744363, null), ag6.M0(2131744362, null)));
        int measuredWidth = ijbVar.getMeasuredWidth() - pl.M(100.0f);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            pdb pdbVar = (pdb) obj;
            TextPaint textPaint = pdbVar.e;
            String str = pdbVar.a;
            int length = str.length();
            Rect rect = pdbVar.r;
            textPaint.getTextBounds(str, 0, length, rect);
            int width = rect.width();
            TextPaint textPaint2 = pdbVar.f;
            String str2 = pdbVar.b;
            textPaint2.getTextBounds(str2, 0, str2.length(), rect);
            int max = Math.max(width, rect.width()) + pl.M(8.0f) + pl.M(88.0f);
            if (max > measuredWidth) {
                measuredWidth = max;
            }
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(pl.M(8.0f) + measuredWidth > ijbVar.getMeasuredWidth() ? ijbVar.getMeasuredWidth() - pl.M(8.0f) : measuredWidth, pl.M(64.0f));
        layoutParams.setMargins(0, pl.M(5.0f), 0, pl.M(5.0f));
        ArrayList arrayList2 = (ArrayList) this.d;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            linearLayout.addView((pdb) obj2, layoutParams);
        }
        TextView textView3 = new TextView(context);
        textView3.setTextColor(-1);
        textView3.setTypeface(pl.o());
        textView3.setText(ag6.M0(2131744368, null));
        textView3.setTextSize(1, 14.0f);
        linearLayout.addView(textView3, j0f.k(0.0f, 73.0f, 0.0f, 0.0f, -2, -2));
        addView(linearLayout, j0f.e(-1, -2, 17));
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getContext().getResources(), pl.j2(12.0f, 10, ijbVar));
        bitmapDrawable.setColorFilter(new PorterDuffColorFilter(-587202560, PorterDuff.Mode.DST_OVER));
        imageView.setImageDrawable(bitmapDrawable);
        getViewTreeObserver().addOnGlobalLayoutListener(new odb(this, textView3, ijbVar, textView2));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = (ValueAnimator) this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e = ofFloat;
        if (z) {
            ofFloat.setStartDelay(50L);
        }
        ((ValueAnimator) this.e).setDuration(350L);
        ((ValueAnimator) this.e).setInterpolator(new AccelerateDecelerateInterpolator());
        ((ValueAnimator) this.e).getCurrentPlayTime();
        ((ValueAnimator) this.e).addListener(new kcb(this, (byte) 1));
        ((ValueAnimator) this.e).addUpdateListener(new saa(this, (byte) 22));
        ((ValueAnimator) this.e).start();
        pl.f3((icb) this.f, (((pdb) ((ArrayList) this.d).get(this.c)).c.n() << 1) + 100);
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.d;
        pl.r((icb) this.f);
        ValueAnimator valueAnimator = (ValueAnimator) this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e = null;
        }
        int i = this.b;
        if (i != -1) {
            pdb pdbVar = (pdb) arrayList.get(i);
            u89 u89Var = pdbVar.c;
            u89Var.I(0);
            u89Var.stop();
            pdbVar.n = 0.0f;
            pdbVar.invalidate();
        }
        pdb pdbVar2 = (pdb) arrayList.get(this.c);
        u89 u89Var2 = pdbVar2.c;
        u89Var2.I(0);
        u89Var2.stop();
        pdbVar2.n = 0.0f;
        pdbVar2.invalidate();
        c();
    }

    public final void c() {
        int i = this.c + 1;
        this.c = i;
        ArrayList arrayList = (ArrayList) this.d;
        if (i >= arrayList.size()) {
            this.c = 0;
        }
        int i2 = this.b + 1;
        this.b = i2;
        if (i2 >= arrayList.size()) {
            this.b = 0;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                int v0 = lvb.v0(lvb.h5, (hvb) this.e);
                Paint paint = (Paint) this.d;
                if (paint.getShader() == null || this.b != v0 || this.c != getHeight()) {
                    this.b = v0;
                    this.c = getHeight();
                    int alpha = Color.alpha(v0);
                    paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(24.0f), new int[]{mo2.o(v0, 0), mo2.o(v0, (alpha * 153) / 255), mo2.o(v0, (alpha * 230) / 255), v0}, new float[]{0.0f, 0.45f, 0.8f, 1.0f}, Shader.TileMode.CLAMP));
                }
                paint.setAlpha((int) (((float[]) this.f)[0] * 255.0f));
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public il9(Context context, hvb hvbVar, float[] fArr) {
        super(context);
        this.e = hvbVar;
        this.f = fArr;
        this.d = new Paint();
        setWillNotDraw(false);
    }
}
