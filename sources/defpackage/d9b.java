package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextPaint;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class d9b extends FrameLayout {
    public final ArrayList a;
    public ValueAnimator b;
    public int c;
    public int d;
    public final mma e;

    public d9b(Context context, zeb zebVar) {
        super(context);
        this.c = -1;
        int i = 0;
        this.d = 0;
        this.e = new mma(this, (byte) 26);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(imageView, -1, -1);
        View view = new View(context);
        view.setBackgroundColor(1677721600);
        addView(view, -1, -1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, hm.L(48.0f), 0, hm.L(48.0f));
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(hm.o());
        textView.setText(nd6.M0(2131744388, null));
        textView.setTextSize(1, 20.0f);
        linearLayout.addView(textView, dve.o(-2, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextColor(-1761607681);
        textView2.setText(nd6.M0(2131744385, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, dve.k(68.0f, 8.0f, 68.0f, 36.0f, -2, -2));
        ArrayList arrayList = new ArrayList(4);
        this.a = arrayList;
        arrayList.add(new c9b(context, 2131624227, nd6.M0(2131744392, null), nd6.M0(2131744391, null)));
        arrayList.add(new c9b(context, 2131624229, nd6.M0(2131744387, null), nd6.M0(2131744386, null)));
        arrayList.add(new c9b(context, 2131624226, nd6.M0(2131744394, null), nd6.M0(2131744393, null)));
        arrayList.add(new c9b(context, 2131624228, nd6.M0(2131744390, null), nd6.M0(2131744389, null)));
        int measuredWidth = zebVar.getMeasuredWidth() - hm.L(100.0f);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            c9b c9bVar = (c9b) obj;
            TextPaint textPaint = c9bVar.e;
            String str = c9bVar.a;
            int length = str.length();
            Rect rect = c9bVar.r;
            textPaint.getTextBounds(str, 0, length, rect);
            int width = rect.width();
            TextPaint textPaint2 = c9bVar.f;
            String str2 = c9bVar.b;
            textPaint2.getTextBounds(str2, 0, str2.length(), rect);
            int max = Math.max(width, rect.width()) + hm.L(8.0f) + hm.L(88.0f);
            if (max > measuredWidth) {
                measuredWidth = max;
            }
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(hm.L(8.0f) + measuredWidth > zebVar.getMeasuredWidth() ? zebVar.getMeasuredWidth() - hm.L(8.0f) : measuredWidth, hm.L(64.0f));
        layoutParams.setMargins(0, hm.L(5.0f), 0, hm.L(5.0f));
        ArrayList arrayList2 = this.a;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            linearLayout.addView((c9b) obj2, layoutParams);
        }
        TextView textView3 = new TextView(context);
        textView3.setTextColor(-1);
        textView3.setTypeface(hm.o());
        textView3.setText(nd6.M0(2131744395, null));
        textView3.setTextSize(1, 14.0f);
        linearLayout.addView(textView3, dve.k(0.0f, 73.0f, 0.0f, 0.0f, -2, -2));
        addView(linearLayout, dve.e(-1, -2, 17));
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getContext().getResources(), hm.h2(12.0f, 10, zebVar));
        bitmapDrawable.setColorFilter(new PorterDuffColorFilter(-587202560, PorterDuff.Mode.DST_OVER));
        imageView.setImageDrawable(bitmapDrawable);
        getViewTreeObserver().addOnGlobalLayoutListener(new b9b(this, textView3, zebVar, textView2));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.b = ofFloat;
        if (z) {
            ofFloat.setStartDelay(50L);
        }
        this.b.setDuration(350L);
        this.b.setInterpolator(new AccelerateDecelerateInterpolator());
        this.b.getCurrentPlayTime();
        this.b.addListener(new z89(this, (byte) 27));
        this.b.addUpdateListener(new pia(this, (byte) 16));
        this.b.start();
        hm.d3(this.e, (((c9b) this.a.get(this.d)).c.m() << 1) + 100);
    }

    public final void b() {
        hm.r(this.e);
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.b = null;
        }
        int i = this.c;
        ArrayList arrayList = this.a;
        if (i != -1) {
            c9b c9bVar = (c9b) arrayList.get(i);
            q49 q49Var = c9bVar.c;
            q49Var.H(0);
            q49Var.stop();
            c9bVar.n = 0.0f;
            c9bVar.invalidate();
        }
        c9b c9bVar2 = (c9b) arrayList.get(this.d);
        q49 q49Var2 = c9bVar2.c;
        q49Var2.H(0);
        q49Var2.stop();
        c9bVar2.n = 0.0f;
        c9bVar2.invalidate();
        c();
    }

    public final void c() {
        int i = this.d + 1;
        this.d = i;
        ArrayList arrayList = this.a;
        if (i >= arrayList.size()) {
            this.d = 0;
        }
        int i2 = this.c + 1;
        this.c = i2;
        if (i2 >= arrayList.size()) {
            this.c = 0;
        }
    }
}
