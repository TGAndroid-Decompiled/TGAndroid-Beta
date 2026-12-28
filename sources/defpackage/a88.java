package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.security.KeyStoreException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public class a88 extends FrameLayout implements uv7 {
    public static final int[] m0 = {2131296594, 2131296595, 2131296596, 2131296597, 2131296598, 2131296599, 2131296600, 2131296601, 2131296602, 2131296603, 2131296604, 2131296606};
    public final ImageView H;
    public final ImageView I;
    public final View J;
    public int K;
    public final y65 L;
    public final kn0 M;
    public Bitmap N;
    public Canvas O;
    public int P;
    public final sa9 Q;
    public final Rect R;
    public y78 S;
    public boolean T;
    public AnimatorSet U;
    public AnimatorSet V;
    public ValueAnimator W;
    public Drawable a;
    public xxa a0;
    public final FrameLayout b;
    public final LinkedList b0;
    public final TextView c;
    public final LinkedList c0;
    public final FrameLayout d;
    public final ArrayList d0;
    public final a6 e;
    public float e0;
    public final ArrayList f;
    public int f0;
    public final bv6 g0;
    public final FrameLayout h;
    public int h0;
    public n46 i0;
    public boolean j0;
    public ValueAnimator k0;
    public final int[] l0;
    public final x78 n;
    public final EditTextBoldCursor r;
    public final v78 s;
    public final u6a w;
    public final TextView x;
    public final TextView y;

    public a88(Context context) {
        super(context);
        int i;
        String M0 = ki6.M0(2131743299, null);
        int i2 = 0;
        this.K = 0;
        y65 y65Var = new y65();
        this.L = y65Var;
        kn0 kn0Var = new kn0(y65Var, y65Var, y65Var);
        this.M = kn0Var;
        wg9 wg9Var = new wg9(0, false);
        this.R = new Rect();
        this.b0 = new LinkedList();
        this.c0 = new LinkedList();
        this.d0 = new ArrayList();
        this.f0 = -12;
        this.g0 = new bv6(this, (byte) 10);
        this.j0 = true;
        this.l0 = new int[2];
        setWillNotDraw(false);
        setVisibility(8);
        u6a u6aVar = new u6a(this, context);
        this.w = u6aVar;
        u6aVar.setWillNotDraw(false);
        addView(u6aVar, nqh.c(-1.0f, -1));
        kn0Var.h = new wff(u6aVar);
        kn0Var.i = u6aVar;
        kn0Var.g = wg9Var;
        ?? imageView = new ImageView(context);
        this.Q = imageView;
        imageView.f(2131624132, 58, 58, null);
        imageView.setAutoRepeat(false);
        addView((View) imageView, nqh.e(58, 58, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        u6aVar.addView(frameLayout, nqh.c(-1.0f, -1));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 18.33f);
        textView.setGravity(1);
        textView.setTypeface(nm.o());
        textView.setAlpha(0.0f);
        TextView m = vs8.m(frameLayout, textView, nqh.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 128.0f), context);
        this.y = m;
        m.setTextColor(-1);
        m.setTextSize(1, 15.0f);
        m.setGravity(1);
        m.setVisibility(4);
        u6aVar.addView(m, nqh.e(-2, -2, 17));
        v78 v78Var = new v78(this, context);
        this.s = v78Var;
        frameLayout.addView(v78Var, nqh.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 46.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.r = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 36.0f);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setGravity(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setCursorColor(-1);
        editTextBoldCursor.setCursorSize(nm.M(32.0f));
        frameLayout.addView(editTextBoldCursor, nqh.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 0.0f));
        editTextBoldCursor.setOnEditorActionListener(new s6(this, (byte) 19));
        editTextBoldCursor.addTextChangedListener(new h25(this, (byte) 13));
        editTextBoldCursor.setCustomSelectionActionModeCallback(new l78((byte) 1));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setImageResource(2131232543);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackgroundResource(2131230885);
        frameLayout.addView(imageView2, nqh.d(60, 60.0f, 85, 0.0f, 0.0f, 10.0f, 4.0f));
        imageView2.setContentDescription(ki6.M0(2131751277, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final a88 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                LinkedList linkedList;
                a88 a88Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                int i4;
                boolean z3;
                boolean z4;
                byte b = r2;
                a88 a88Var2 = this.b;
                switch (b) {
                    case 0:
                        a88Var2.n(false);
                        return;
                    case 1:
                        a88Var2.b();
                        return;
                    default:
                        LinkedList linkedList4 = a88Var2.c0;
                        LinkedList linkedList5 = a88Var2.b0;
                        v78 v78Var2 = a88Var2.s;
                        if (a88Var2.j0 && !a88Var2.T) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            int i5 = 4;
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v78Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v78Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v78Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v78Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v78Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v78Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v78Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v78Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v78Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v78Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    a88Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) v78Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    ArrayList arrayList2 = (ArrayList) v78Var2.b;
                                    z = false;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) v78Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        a88Var = a88Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            v78Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            tg4.g(e, true);
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        int i6 = 1;
                                        int length = sb.length() - 1;
                                        if (length != 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        linkedList = linkedList4;
                                        int i7 = length;
                                        while (i7 < i5) {
                                            TextView textView2 = (TextView) arrayList2.get(i7);
                                            a88 a88Var3 = a88Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = i6;
                                                float[] fArr = new float[i3];
                                                fArr[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property4, fArr));
                                                float[] fArr2 = new float[i3];
                                                fArr2[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property3, fArr2));
                                                float[] fArr3 = new float[i3];
                                                fArr3[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property2, fArr3));
                                                float[] fArr4 = new float[i3];
                                                fArr4[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property, fArr4));
                                                float[] fArr5 = new float[i3];
                                                fArr5[0] = v78Var2.c(i7);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property5, fArr5));
                                            } else {
                                                linkedList3 = linkedList5;
                                                i3 = i6;
                                            }
                                            TextView textView3 = (TextView) arrayList.get(i7);
                                            if (textView3.getAlpha() != 0.0f) {
                                                float[] fArr6 = new float[i3];
                                                fArr6[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property4, fArr6));
                                                float[] fArr7 = new float[i3];
                                                fArr7[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property3, fArr7));
                                                float[] fArr8 = new float[i3];
                                                fArr8[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property2, fArr8));
                                                float[] fArr9 = new float[i3];
                                                fArr9[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property, fArr9));
                                                i4 = i7;
                                                float[] fArr10 = new float[i3];
                                                fArr10[0] = v78Var2.c(i7);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr10));
                                            } else {
                                                i4 = i7;
                                            }
                                            i7 = i4 + 1;
                                            linkedList5 = linkedList3;
                                            a88Var2 = a88Var3;
                                            i5 = 4;
                                            i6 = 1;
                                        }
                                        a88Var = a88Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i8 = 0; i8 < length; i8++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), property5, v78Var2.c(i8)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), property5, v78Var2.c(i8)));
                                        }
                                        fh0 fh0Var = (fh0) v78Var2.f;
                                        if (fh0Var != null) {
                                            nm.r(fh0Var);
                                            v78Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) v78Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        v78Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) v78Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) v78Var2.e).addListener(new u78(v78Var2, (byte) 1));
                                        ((AnimatorSet) v78Var2.e).start();
                                        ((a88) v78Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            a88 a88Var4 = a88Var;
                            if (intValue != 11) {
                                Drawable drawable = a88Var4.a;
                                if (drawable instanceof wn7) {
                                    wn7 wn7Var = (wn7) drawable;
                                    wn7Var.A = null;
                                    wn7Var.A();
                                    float f = wn7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            wn7Var.z();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        wn7Var.y(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            a88Var4.a(wn7Var);
                                        } else {
                                            LinkedList linkedList6 = linkedList2;
                                            linkedList6.offer(new dy6(a88Var4, z3, wn7Var, (byte) 7));
                                            LinkedList linkedList7 = linkedList;
                                            linkedList7.offer(Boolean.valueOf(z3));
                                            ?? arrayList4 = new ArrayList();
                                            ?? arrayList5 = new ArrayList();
                                            for (int i9 = z; i9 < linkedList6.size(); i9++) {
                                                Runnable runnable = (Runnable) linkedList6.get(i9);
                                                Boolean bool = (Boolean) linkedList7.get(i9);
                                                if (bool != null && bool.booleanValue() != z3) {
                                                    arrayList4.add(runnable);
                                                    arrayList5.add(Integer.valueOf((int) i9));
                                                }
                                            }
                                            int size = arrayList4.size();
                                            for (int i10 = z; i10 < size; i10++) {
                                                linkedList6.remove((Runnable) arrayList4.get(i10));
                                            }
                                            Collections.sort(arrayList5, new yk7((byte) 6));
                                            int size2 = arrayList5.size();
                                            for (int i11 = z; i11 < size2; i11++) {
                                                linkedList7.remove(((Integer) arrayList5.get(i11)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) v78Var2.d).length() == 4) {
                                a88Var4.n(z);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView3 = new ImageView(context);
        this.I = imageView3;
        imageView3.setImageResource(2131231198);
        imageView3.setScaleType(scaleType);
        imageView3.setBackgroundResource(2131230885);
        frameLayout.addView(imageView3, nqh.d(60, 60.0f, 83, 10.0f, 0.0f, 0.0f, 4.0f));
        imageView3.setContentDescription(ki6.M0(2131754877, null));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final a88 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                LinkedList linkedList;
                a88 a88Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                int i4;
                boolean z3;
                boolean z4;
                byte b = r2;
                a88 a88Var2 = this.b;
                switch (b) {
                    case 0:
                        a88Var2.n(false);
                        return;
                    case 1:
                        a88Var2.b();
                        return;
                    default:
                        LinkedList linkedList4 = a88Var2.c0;
                        LinkedList linkedList5 = a88Var2.b0;
                        v78 v78Var2 = a88Var2.s;
                        if (a88Var2.j0 && !a88Var2.T) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            int i5 = 4;
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v78Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v78Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v78Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v78Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v78Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v78Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v78Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v78Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v78Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v78Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    a88Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) v78Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    ArrayList arrayList2 = (ArrayList) v78Var2.b;
                                    z = false;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) v78Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        a88Var = a88Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            v78Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            tg4.g(e, true);
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        int i6 = 1;
                                        int length = sb.length() - 1;
                                        if (length != 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        linkedList = linkedList4;
                                        int i7 = length;
                                        while (i7 < i5) {
                                            TextView textView2 = (TextView) arrayList2.get(i7);
                                            a88 a88Var3 = a88Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = i6;
                                                float[] fArr = new float[i3];
                                                fArr[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property4, fArr));
                                                float[] fArr2 = new float[i3];
                                                fArr2[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property3, fArr2));
                                                float[] fArr3 = new float[i3];
                                                fArr3[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property2, fArr3));
                                                float[] fArr4 = new float[i3];
                                                fArr4[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property, fArr4));
                                                float[] fArr5 = new float[i3];
                                                fArr5[0] = v78Var2.c(i7);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property5, fArr5));
                                            } else {
                                                linkedList3 = linkedList5;
                                                i3 = i6;
                                            }
                                            TextView textView3 = (TextView) arrayList.get(i7);
                                            if (textView3.getAlpha() != 0.0f) {
                                                float[] fArr6 = new float[i3];
                                                fArr6[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property4, fArr6));
                                                float[] fArr7 = new float[i3];
                                                fArr7[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property3, fArr7));
                                                float[] fArr8 = new float[i3];
                                                fArr8[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property2, fArr8));
                                                float[] fArr9 = new float[i3];
                                                fArr9[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property, fArr9));
                                                i4 = i7;
                                                float[] fArr10 = new float[i3];
                                                fArr10[0] = v78Var2.c(i7);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr10));
                                            } else {
                                                i4 = i7;
                                            }
                                            i7 = i4 + 1;
                                            linkedList5 = linkedList3;
                                            a88Var2 = a88Var3;
                                            i5 = 4;
                                            i6 = 1;
                                        }
                                        a88Var = a88Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i8 = 0; i8 < length; i8++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), property5, v78Var2.c(i8)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), property5, v78Var2.c(i8)));
                                        }
                                        fh0 fh0Var = (fh0) v78Var2.f;
                                        if (fh0Var != null) {
                                            nm.r(fh0Var);
                                            v78Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) v78Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        v78Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) v78Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) v78Var2.e).addListener(new u78(v78Var2, (byte) 1));
                                        ((AnimatorSet) v78Var2.e).start();
                                        ((a88) v78Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    a88Var = a88Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            a88 a88Var4 = a88Var;
                            if (intValue != 11) {
                                Drawable drawable = a88Var4.a;
                                if (drawable instanceof wn7) {
                                    wn7 wn7Var = (wn7) drawable;
                                    wn7Var.A = null;
                                    wn7Var.A();
                                    float f = wn7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            wn7Var.z();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        wn7Var.y(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            a88Var4.a(wn7Var);
                                        } else {
                                            LinkedList linkedList6 = linkedList2;
                                            linkedList6.offer(new dy6(a88Var4, z3, wn7Var, (byte) 7));
                                            LinkedList linkedList7 = linkedList;
                                            linkedList7.offer(Boolean.valueOf(z3));
                                            ?? arrayList4 = new ArrayList();
                                            ?? arrayList5 = new ArrayList();
                                            for (int i9 = z; i9 < linkedList6.size(); i9++) {
                                                Runnable runnable = (Runnable) linkedList6.get(i9);
                                                Boolean bool = (Boolean) linkedList7.get(i9);
                                                if (bool != null && bool.booleanValue() != z3) {
                                                    arrayList4.add(runnable);
                                                    arrayList5.add(Integer.valueOf((int) i9));
                                                }
                                            }
                                            int size = arrayList4.size();
                                            for (int i10 = z; i10 < size; i10++) {
                                                linkedList6.remove((Runnable) arrayList4.get(i10));
                                            }
                                            Collections.sort(arrayList5, new yk7((byte) 6));
                                            int size2 = arrayList5.size();
                                            for (int i11 = z; i11 < size2; i11++) {
                                                linkedList7.remove(((Integer) arrayList5.get(i11)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) v78Var2.d).length() == 4) {
                                a88Var4.n(z);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        View view = new View(context);
        this.J = view;
        view.setBackgroundColor(822083583);
        frameLayout.addView(view, nqh.a(-1.0f, 1.0f / nm.p, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        u6aVar.addView(frameLayout2, nqh.e(-1, -1, 51));
        a6 a6Var = new a6(context, (byte) 26);
        this.e = a6Var;
        a6Var.setClipChildren(false);
        frameLayout2.addView(a6Var, nqh.e(-2, -2, 17));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b = frameLayout3;
        a6Var.addView(frameLayout3, nqh.e(-2, -2, 49));
        TextView k = g59.k(context, 1, 15.0f);
        k.setTypeface(nm.o());
        k.setTextColor(-1);
        k.setText(M0);
        TextView m2 = vs8.m(frameLayout3, k, nqh.d(-2, -2.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f), context);
        this.c = m2;
        m2.setTextSize(1, 14.0f);
        m2.setTextColor(-1);
        m2.setText((CharSequence) null);
        frameLayout3.addView(m2, nqh.d(-2, -2.0f, 49, 0.0f, 23.0f, 0.0f, 0.0f));
        this.f = new ArrayList(10);
        while (true) {
            if (i2 >= 12) {
                break;
            }
            x78 x78Var = new x78(context);
            cxh.b(x78Var, 0.15f, 1.5f);
            x78Var.setTag(Integer.valueOf(i2));
            int[] iArr = m0;
            if (i2 == 11) {
                x78Var.setBackground(f(x78Var));
                int M = nm.M(30.0f);
                x78Var.setForeground(aje.h0(M, M, M, M, 0, 654311423, 654311423));
                x78Var.setImage(2131231107);
                x78Var.setOnLongClickListener(new ku(this, (byte) 8));
                x78Var.setContentDescription(ki6.M0(2131754916, null));
                x78Var.setNextFocusForwardId(2131296594);
                x78Var.setAccessibilityTraversalBefore(2131296594);
            } else if (i2 == 10) {
                this.n = x78Var;
                x78Var.setBackground(f(x78Var));
                int M2 = nm.M(30.0f);
                x78Var.setForeground(aje.h0(M2, M2, M2, M2, 0, 654311423, 654311423));
                x78Var.setContentDescription(ki6.M0(2131754877, null));
                x78Var.setImage(2131231198);
                x78Var.setNextFocusForwardId(2131296595);
                x78Var.setAccessibilityTraversalBefore(2131296595);
            } else {
                x78Var.setBackground(f(x78Var));
                int M3 = nm.M(30.0f);
                x78Var.setForeground(aje.h0(M3, M3, M3, M3, 0, 654311423, 654311423));
                x78Var.setContentDescription(i2 + "");
                x78Var.setNum(i2);
                if (i2 == 0) {
                    x78Var.setNextFocusForwardId(2131296604);
                    x78Var.setAccessibilityTraversalBefore(2131296604);
                } else if (i2 == 9) {
                    if (g()) {
                        x78Var.setNextFocusForwardId(2131296606);
                        x78Var.setAccessibilityTraversalBefore(2131296606);
                    } else {
                        x78Var.setNextFocusForwardId(2131296594);
                        x78Var.setAccessibilityTraversalBefore(2131296594);
                    }
                } else {
                    int i3 = iArr[i2 + 1];
                    x78Var.setNextFocusForwardId(i3);
                    x78Var.setAccessibilityTraversalBefore(i3);
                }
            }
            x78Var.setId(iArr[i2]);
            x78Var.setOnClickListener(new View.OnClickListener(this) {
                public final a88 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    LinkedList linkedList;
                    a88 a88Var;
                    LinkedList linkedList2;
                    boolean z;
                    boolean z2;
                    LinkedList linkedList3;
                    int i32;
                    int i4;
                    boolean z3;
                    boolean z4;
                    byte b = r2;
                    a88 a88Var2 = this.b;
                    switch (b) {
                        case 0:
                            a88Var2.n(false);
                            return;
                        case 1:
                            a88Var2.b();
                            return;
                        default:
                            LinkedList linkedList4 = a88Var2.c0;
                            LinkedList linkedList5 = a88Var2.b0;
                            v78 v78Var2 = a88Var2.s;
                            if (a88Var2.j0 && !a88Var2.T) {
                                int intValue = ((Integer) view2.getTag()).intValue();
                                int i5 = 4;
                                switch (intValue) {
                                    case 0:
                                        linkedList = linkedList4;
                                        a88Var = a88Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        v78Var2.a("0");
                                        z2 = z;
                                        break;
                                    case 1:
                                        linkedList = linkedList4;
                                        a88Var = a88Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        v78Var2.a("1");
                                        z2 = z;
                                        break;
                                    case 2:
                                        linkedList = linkedList4;
                                        a88Var = a88Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        v78Var2.a("2");
                                        z2 = z;
                                        break;
                                    case 3:
                                        linkedList = linkedList4;
                                        a88Var = a88Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        v78Var2.a("3");
                                        z2 = z;
                                        break;
                                    case 4:
                                        linkedList = linkedList4;
                                        a88Var = a88Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        v78Var2.a("4");
                                        z2 = z;
                                        break;
                                    case 5:
                                        linkedList = linkedList4;
                                        a88Var = a88Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        v78Var2.a("5");
                                        z2 = z;
                                        break;
                                    case 6:
                                        linkedList = linkedList4;
                                        a88Var = a88Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        v78Var2.a("6");
                                        z2 = z;
                                        break;
                                    case 7:
                                        linkedList = linkedList4;
                                        a88Var = a88Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        v78Var2.a("7");
                                        z2 = z;
                                        break;
                                    case 8:
                                        linkedList = linkedList4;
                                        a88Var = a88Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        v78Var2.a("8");
                                        z2 = z;
                                        break;
                                    case 9:
                                        linkedList = linkedList4;
                                        a88Var = a88Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        v78Var2.a("9");
                                        z2 = z;
                                        break;
                                    case 10:
                                        linkedList = linkedList4;
                                        a88Var = a88Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        a88Var.b();
                                        z2 = z;
                                        break;
                                    case 11:
                                        ArrayList arrayList = (ArrayList) v78Var2.c;
                                        Property property = View.TRANSLATION_Y;
                                        Property property2 = View.ALPHA;
                                        Property property3 = View.SCALE_Y;
                                        Property property4 = View.SCALE_X;
                                        ArrayList arrayList2 = (ArrayList) v78Var2.b;
                                        z = false;
                                        Property property5 = View.TRANSLATION_X;
                                        StringBuilder sb = (StringBuilder) v78Var2.d;
                                        if (sb.length() == 0) {
                                            linkedList = linkedList4;
                                            a88Var = a88Var2;
                                            linkedList2 = linkedList5;
                                            z2 = z;
                                            break;
                                        } else {
                                            try {
                                                v78Var2.performHapticFeedback(3);
                                            } catch (Exception e) {
                                                tg4.g(e, true);
                                            }
                                            ArrayList arrayList3 = new ArrayList();
                                            int i6 = 1;
                                            int length = sb.length() - 1;
                                            if (length != 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            linkedList = linkedList4;
                                            int i7 = length;
                                            while (i7 < i5) {
                                                TextView textView2 = (TextView) arrayList2.get(i7);
                                                a88 a88Var3 = a88Var2;
                                                if (textView2.getAlpha() != 0.0f) {
                                                    linkedList3 = linkedList5;
                                                    i32 = i6;
                                                    float[] fArr = new float[i32];
                                                    fArr[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView2, property4, fArr));
                                                    float[] fArr2 = new float[i32];
                                                    fArr2[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView2, property3, fArr2));
                                                    float[] fArr3 = new float[i32];
                                                    fArr3[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView2, property2, fArr3));
                                                    float[] fArr4 = new float[i32];
                                                    fArr4[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView2, property, fArr4));
                                                    float[] fArr5 = new float[i32];
                                                    fArr5[0] = v78Var2.c(i7);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView2, property5, fArr5));
                                                } else {
                                                    linkedList3 = linkedList5;
                                                    i32 = i6;
                                                }
                                                TextView textView3 = (TextView) arrayList.get(i7);
                                                if (textView3.getAlpha() != 0.0f) {
                                                    float[] fArr6 = new float[i32];
                                                    fArr6[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property4, fArr6));
                                                    float[] fArr7 = new float[i32];
                                                    fArr7[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property3, fArr7));
                                                    float[] fArr8 = new float[i32];
                                                    fArr8[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property2, fArr8));
                                                    float[] fArr9 = new float[i32];
                                                    fArr9[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property, fArr9));
                                                    i4 = i7;
                                                    float[] fArr10 = new float[i32];
                                                    fArr10[0] = v78Var2.c(i7);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr10));
                                                } else {
                                                    i4 = i7;
                                                }
                                                i7 = i4 + 1;
                                                linkedList5 = linkedList3;
                                                a88Var2 = a88Var3;
                                                i5 = 4;
                                                i6 = 1;
                                            }
                                            a88Var = a88Var2;
                                            linkedList2 = linkedList5;
                                            if (length == 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            for (int i8 = 0; i8 < length; i8++) {
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), property5, v78Var2.c(i8)));
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), property5, v78Var2.c(i8)));
                                            }
                                            fh0 fh0Var = (fh0) v78Var2.f;
                                            if (fh0Var != null) {
                                                nm.r(fh0Var);
                                                v78Var2.f = null;
                                            }
                                            AnimatorSet animatorSet = (AnimatorSet) v78Var2.e;
                                            if (animatorSet != null) {
                                                animatorSet.cancel();
                                            }
                                            AnimatorSet animatorSet2 = new AnimatorSet();
                                            v78Var2.e = animatorSet2;
                                            animatorSet2.setDuration(150L);
                                            ((AnimatorSet) v78Var2.e).playTogether(arrayList3);
                                            ((AnimatorSet) v78Var2.e).addListener(new u78(v78Var2, (byte) 1));
                                            ((AnimatorSet) v78Var2.e).start();
                                            ((a88) v78Var2.h).e();
                                            z2 = true;
                                            break;
                                        }
                                    default:
                                        linkedList = linkedList4;
                                        a88Var = a88Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        z2 = z;
                                        break;
                                }
                                a88 a88Var4 = a88Var;
                                if (intValue != 11) {
                                    Drawable drawable = a88Var4.a;
                                    if (drawable instanceof wn7) {
                                        wn7 wn7Var = (wn7) drawable;
                                        wn7Var.A = null;
                                        wn7Var.A();
                                        float f = wn7Var.f;
                                        if (intValue == 10) {
                                            if (z2) {
                                                wn7Var.z();
                                                z4 = true;
                                            } else {
                                                z4 = z;
                                            }
                                            z3 = z;
                                        } else {
                                            z3 = true;
                                            wn7Var.y(true);
                                            z4 = true;
                                        }
                                        if (z4) {
                                            if (f >= 1.0f) {
                                                a88Var4.a(wn7Var);
                                            } else {
                                                LinkedList linkedList6 = linkedList2;
                                                linkedList6.offer(new dy6(a88Var4, z3, wn7Var, (byte) 7));
                                                LinkedList linkedList7 = linkedList;
                                                linkedList7.offer(Boolean.valueOf(z3));
                                                ?? arrayList4 = new ArrayList();
                                                ?? arrayList5 = new ArrayList();
                                                for (int i9 = z; i9 < linkedList6.size(); i9++) {
                                                    Runnable runnable = (Runnable) linkedList6.get(i9);
                                                    Boolean bool = (Boolean) linkedList7.get(i9);
                                                    if (bool != null && bool.booleanValue() != z3) {
                                                        arrayList4.add(runnable);
                                                        arrayList5.add(Integer.valueOf((int) i9));
                                                    }
                                                }
                                                int size = arrayList4.size();
                                                for (int i10 = z; i10 < size; i10++) {
                                                    linkedList6.remove((Runnable) arrayList4.get(i10));
                                                }
                                                Collections.sort(arrayList5, new yk7((byte) 6));
                                                int size2 = arrayList5.size();
                                                for (int i11 = z; i11 < size2; i11++) {
                                                    linkedList7.remove(((Integer) arrayList5.get(i11)).intValue());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (((StringBuilder) v78Var2.d).length() == 4) {
                                    a88Var4.n(z);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            });
            this.f.add(x78Var);
            i2++;
        }
        for (i = 11; i >= 0; i--) {
            this.e.addView((FrameLayout) this.f.get(i), nqh.e(60, 60, 51));
        }
        c();
    }

    public final void a(wn7 wn7Var) {
        xxa xxaVar = this.a0;
        if (xxaVar != null && xxaVar.f) {
            xxaVar.d();
        }
        op4 op4Var = new op4(0.0f);
        wn7Var.A = new e58(op4Var, (byte) 3);
        wn7Var.A();
        xxa xxaVar2 = new xxa(op4Var);
        xxaVar2.m = mq1.k(100.0f, 300.0f, 1.0f);
        this.a0 = xxaVar2;
        xxaVar2.a(new q31(this, wn7Var, (byte) 4));
        this.a0.b(new j30(wn7Var, (byte) 9));
        this.a0.h();
    }

    public final void b() {
        Activity X;
        c88 c88Var;
        if (!this.T && (X = nm.X(getContext())) != null && this.n.getVisibility() == 0 && !a.x) {
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                ArrayList arrayList = launchActivity.D0;
                if (arrayList.isEmpty() && (c88Var = launchActivity.C0) != null) {
                    if (this != c88Var.b) {
                        return;
                    }
                } else if (h50.g(1, arrayList) != this) {
                    return;
                }
            }
            try {
                if (new dl0(new cl0(getContext())).a(15) == 0 && ykh.d() && !ykh.a()) {
                    i75 i75Var = new i75(LaunchActivity.N1, pe.k(getContext()), new oq0(this, (byte) 1));
                    gl0 gl0Var = new gl0();
                    gl0Var.a = ki6.M0(2131743299, null);
                    gl0Var.c = ki6.M0(2131743241, null);
                    gl0Var.d = (byte) 15;
                    i75Var.u(gl0Var.a(), null);
                    o(false);
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    public final void c() {
        int i;
        int i2;
        boolean g = g();
        if (g) {
            i = 0;
        } else {
            i = 8;
        }
        x78 x78Var = this.n;
        x78Var.setVisibility(i);
        if (fna.p == 1) {
            this.I.setVisibility(x78Var.getVisibility());
        }
        if (fna.p == 1) {
            i2 = 2131751039;
        } else if (g) {
            i2 = 2131751040;
        } else {
            i2 = 2131751041;
        }
        this.c.setText(ki6.M0(i2, null));
    }

    public final void d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > fna.s) {
            long j = fna.r - (elapsedRealtime - fna.s);
            fna.r = j;
            if (j < 0) {
                fna.r = 0L;
            }
        }
        fna.s = elapsedRealtime;
        fna.z();
        long j2 = fna.r;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        EditTextBoldCursor editTextBoldCursor = this.r;
        FrameLayout frameLayout = this.h;
        bv6 bv6Var = this.g0;
        TextView textView = this.y;
        if (i > 0) {
            int max = Math.max(1, (int) Math.ceil(j2 / 1000.0d));
            if (max != this.h0) {
                textView.setText(ki6.a0(null, null, 2131743484, ki6.G(max, "Seconds", new Object[0])));
                this.h0 = max;
            }
            if (textView.getVisibility() != 0) {
                textView.setVisibility(0);
                frameLayout.setVisibility(4);
                o(false);
                nm.x1(editTextBoldCursor);
            }
            nm.r(bv6Var);
            nm.i3(bv6Var, 100L);
            return;
        }
        nm.r(bv6Var);
        if (textView.getVisibility() == 0) {
            textView.setVisibility(4);
            frameLayout.setVisibility(0);
            o(true);
            if (fna.p == 1) {
                nm.J3(editTextBoldCursor);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.S1) {
            c();
            if (((Boolean) objArr[0]).booleanValue() && fna.v) {
                b();
            }
        } else if (i == yv7.q0 && objArr[0] != this) {
            setVisibility(8);
            j();
        }
    }

    public final void e() {
        boolean z;
        float f;
        float f2;
        v78 v78Var = this.s;
        if (v78Var != null && ((StringBuilder) v78Var.d).length() <= 0) {
            z = false;
        } else {
            z = true;
        }
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
            ViewPropertyAnimator animate = frameLayout.animate();
            float f3 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            if (z) {
                f2 = 0.8f;
            } else {
                f2 = 1.0f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (z) {
                f3 = 0.8f;
            }
            vs8.u(scaleX.scaleY(f3), h63.h, 320L);
        }
    }

    public final z78 f(x78 x78Var) {
        nn0 nn0Var = new nn0(null);
        nn0Var.e = new q78((byte) 0);
        if (Build.VERSION.SDK_INT < 29) {
            nn0Var.f(1308622847, 1308622847);
            nn0Var.e(452984831, 452984831);
            float O = nm.O(1.0f);
            float O2 = nm.O(0.6666667f);
            nn0Var.f = O;
            nn0Var.h = O2;
        }
        in0 c = this.M.c(x78Var, nn0Var, true);
        c.s(nm.M(30.0f));
        return new z78(c);
    }

    public final boolean g() {
        if (nm.X(getContext()) != null && fna.B) {
            try {
                Context context = a.b;
                if (ym4.b(context) && ym4.a(context) && ykh.d()) {
                    if (!ykh.a()) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                tg4.g(th, true);
            }
        }
        return false;
    }

    public final boolean i() {
        n46 n46Var = this.i0;
        if (n46Var != null && n46Var.c()) {
            nm.x1(this.r);
            return false;
        }
        return true;
    }

    public final void k() {
        nm.r(this.g0);
    }

    public final void l() {
        if (!this.T) {
            d();
            if (this.y.getVisibility() != 0) {
                if (fna.p == 1) {
                    EditTextBoldCursor editTextBoldCursor = this.r;
                    if (editTextBoldCursor != null) {
                        editTextBoldCursor.requestFocus();
                        nm.J3(editTextBoldCursor);
                    }
                    nm.i3(new n78(this, (byte) 0), 200L);
                }
                b();
            }
        }
    }

    public final void m(boolean z, int i, int i2, j66 j66Var) {
        View currentFocus;
        boolean z2;
        wf0 wf0Var;
        int i3;
        int i4;
        if (getVisibility() != 0) {
            this.T = false;
        }
        c();
        d();
        Activity X = nm.X(getContext());
        int i5 = fna.p;
        TextView textView = this.y;
        EditTextBoldCursor editTextBoldCursor = this.r;
        if (i5 == 1) {
            if (!z && textView.getVisibility() != 0 && editTextBoldCursor != null) {
                editTextBoldCursor.requestFocus();
                nm.J3(editTextBoldCursor);
            }
        } else if (X != null && (currentFocus = X.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
            nm.x1(X.getCurrentFocus());
        }
        if (getVisibility() == 0) {
            return;
        }
        setTranslationY(0.0f);
        this.a = null;
        boolean z3 = aje.q0() instanceof wn7;
        u6a u6aVar = this.w;
        if (z3) {
            z2 = !aje.I.o();
            this.a = aje.q0();
            u6aVar.setBackgroundColor(-1090519040);
        } else {
            if (aje.V && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(aje.I0()) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(aje.I0())) {
                vie vieVar = aje.I.m0;
                if (vieVar != null && (i3 = vieVar.d) != 0 && (i4 = vieVar.e) != 0) {
                    wf0Var = new wf0(wf0.c(vieVar.h), new int[]{i3, i4});
                } else {
                    wf0Var = null;
                }
                this.a = wf0Var;
                if (wf0Var == null) {
                    this.a = aje.q0();
                }
                if (this.a instanceof wf0) {
                    u6aVar.setBackgroundColor(570425344);
                } else {
                    u6aVar.setBackgroundColor(-1090519040);
                }
            } else {
                if (!"d".equals(aje.I0())) {
                    String I0 = aje.I0();
                    if (!aje.g0 && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(I0) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(I0)) {
                        Drawable q0 = aje.q0();
                        this.a = q0;
                        if (q0 instanceof wf0) {
                            u6aVar.setBackgroundColor(570425344);
                        } else if (q0 != null) {
                            u6aVar.setBackgroundColor(-1090519040);
                        } else {
                            u6aVar.setBackgroundColor(-11436898);
                        }
                    }
                }
                u6aVar.setBackgroundColor(-11436898);
            }
            z2 = false;
        }
        Drawable drawable = this.a;
        if (drawable instanceof wn7) {
            wn7 wn7Var = (wn7) drawable;
            int[] iArr = wn7Var.a;
            if (z2) {
                int[] iArr2 = new int[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    iArr2[i6] = aje.a(0.14f, 0.0f, iArr[i6]);
                }
                iArr = iArr2;
            }
            this.a = new wn7(false, iArr[0], iArr[1], iArr[2], iArr[3]);
            if (wn7Var.t != null && wn7Var.s < 0) {
                u6aVar.setBackgroundColor(2130706432);
            } else {
                u6aVar.setBackgroundColor(570425344);
            }
            ((wn7) this.a).t(u6aVar);
        }
        this.x.setText(ki6.M0(2131754185, null));
        int i7 = fna.p;
        ImageView imageView = this.I;
        ImageView imageView2 = this.H;
        a6 a6Var = this.e;
        v78 v78Var = this.s;
        if (i7 == 0) {
            if (textView.getVisibility() != 0) {
                a6Var.setVisibility(0);
            }
            editTextBoldCursor.setVisibility(8);
            v78Var.setVisibility(0);
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
        } else if (i7 == 1) {
            editTextBoldCursor.setFilters(new InputFilter[0]);
            editTextBoldCursor.setInputType(129);
            a6Var.setVisibility(8);
            editTextBoldCursor.setFocusable(true);
            editTextBoldCursor.setFocusableInTouchMode(true);
            editTextBoldCursor.setVisibility(0);
            v78Var.setVisibility(8);
            imageView2.setVisibility(0);
            imageView.setVisibility(this.n.getVisibility());
        }
        setVisibility(0);
        editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor.setText("");
        v78Var.b(false);
        if (z) {
            setAlpha(0.0f);
            getViewTreeObserver().addOnGlobalLayoutListener(new t78(this, i, i2, j66Var));
            requestLayout();
        } else {
            setAlpha(1.0f);
            this.e0 = 1.0f;
            h(1.0f);
            sa9 sa9Var = this.Q;
            sa9Var.setScaleX(1.0f);
            sa9Var.setScaleY(1.0f);
            sa9Var.i();
            sa9Var.getAnimatedDrawable().J(38, false, false);
            if (j66Var != null) {
                j66Var.run();
            }
        }
        setOnTouchListener(new q52((byte) 11));
    }

    public final void n(boolean z) {
        String str;
        if (!this.T && getVisibility() == 0) {
            EditTextBoldCursor editTextBoldCursor = this.r;
            if (!z) {
                if (fna.r <= 0) {
                    int i = fna.p;
                    v78 v78Var = this.s;
                    if (i == 0) {
                        str = ((StringBuilder) v78Var.d).toString();
                    } else if (i != 1) {
                        str = "";
                    } else {
                        str = editTextBoldCursor.getText().toString();
                    }
                    int length = str.length();
                    FrameLayout frameLayout = this.b;
                    oy0 oy0Var = oy0.NOTIFICATION_ERROR;
                    if (length == 0) {
                        oy0Var.a();
                        int i2 = -this.f0;
                        this.f0 = i2;
                        nm.F3(i2, frameLayout, null);
                        return;
                    } else if (!fna.g(str)) {
                        fna.r();
                        if (fna.r > 0) {
                            d();
                        }
                        editTextBoldCursor.setText("");
                        v78Var.b(true);
                        oy0Var.a();
                        int i3 = -this.f0;
                        this.f0 = i3;
                        nm.F3(i3, frameLayout, null);
                        Drawable drawable = this.a;
                        if (drawable instanceof wn7) {
                            wn7 wn7Var = (wn7) drawable;
                            LinkedList linkedList = this.b0;
                            linkedList.clear();
                            LinkedList linkedList2 = this.c0;
                            linkedList2.clear();
                            xxa xxaVar = this.a0;
                            if (xxaVar != null && xxaVar.f) {
                                linkedList.offer(new un7(wn7Var, (byte) 2));
                                linkedList2.offer(Boolean.FALSE);
                                return;
                            }
                            wn7Var.p(true);
                            return;
                        }
                        return;
                    }
                } else {
                    return;
                }
            }
            this.T = true;
            k();
            fna.t = 0;
            editTextBoldCursor.clearFocus();
            nm.x1(editTextBoldCursor);
            if (ykh.d() && ykh.a()) {
                try {
                    ykh.c().deleteEntry("tmessages_passcode");
                } catch (KeyStoreException e) {
                    tg4.g(e, true);
                }
                ykh.c = null;
                ykh.b(false);
            }
            fna.v = false;
            fna.z();
            yv7.e().k(yv7.p0, new Object[0]);
            setOnTouchListener(null);
            y78 y78Var = this.S;
            if (y78Var != null) {
                y78Var.b(this);
            }
            AnimatorSet animatorSet = this.U;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.U = null;
            }
            AnimatorSet animatorSet2 = this.V;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
                this.V = null;
            }
            sa9 sa9Var = this.Q;
            sa9Var.getAnimatedDrawable().L(71);
            sa9Var.getAnimatedDrawable().J(37, false, false);
            sa9Var.d();
            nm.h3(new n78(this, (byte) 1));
        }
    }

    public final void o(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.k0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.j0 = z;
        float alpha = this.e.getAlpha();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f);
        this.k0 = ofFloat;
        ofFloat.addUpdateListener(new o78(this, (byte) 1));
        this.k0.addListener(new vl4(this, z, (byte) 18));
        this.k0.setInterpolator(h63.h);
        this.k0.setDuration(320L);
        this.k0.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.e().b(this, yv7.S1);
        yv7.e().b(this, yv7.q0);
        if (this.i0 == null && (getParent() instanceof View)) {
            this.i0 = new n46((View) getParent(), false, new gb7(this, (byte) 10));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
        this.T = true;
        AnimatorSet animatorSet = this.U;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.V;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        ValueAnimator valueAnimator = this.W;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.W.cancel();
            this.W = null;
        }
        yv7.e().n(this, yv7.S1);
        yv7.e().n(this, yv7.q0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        View rootView = getRootView();
        int height = (rootView.getHeight() - nm.m) - nm.s1(rootView);
        Rect rect = this.R;
        getWindowVisibleDisplayFrame(rect);
        this.K = height - (rect.bottom - rect.top);
        if (fna.p == 1 && (nm.S1() || getContext().getResources().getConfiguration().orientation != 2)) {
            FrameLayout frameLayout = this.h;
            if (frameLayout.getTag() != null) {
                i5 = ((Integer) frameLayout.getTag()).intValue();
            } else {
                i5 = 0;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams.topMargin = ((i5 + layoutParams.height) - (this.K / 2)) - nm.m;
            frameLayout.setLayoutParams(layoutParams);
        }
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.x;
        int[] iArr = this.l0;
        textView.getLocationInWindow(iArr);
        boolean S1 = nm.S1();
        sa9 sa9Var = this.Q;
        if (!S1 && getContext().getResources().getConfiguration().orientation == 2) {
            int M = iArr[1] - nm.M(100.0f);
            this.P = M;
            sa9Var.setTranslationY(M);
            return;
        }
        int M2 = iArr[1] - nm.M(100.0f);
        this.P = M2;
        sa9Var.setTranslationY(M2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int i3;
        int i4;
        float f2;
        float f3;
        float f4;
        int i5;
        int i6;
        int i7;
        int size = View.MeasureSpec.getSize(i);
        int i8 = nm.q.y;
        int M = nm.M(28.0f);
        int M2 = nm.M(16.0f);
        int M3 = nm.M(60.0f);
        if (!nm.S1() && getContext().getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        View view = this.J;
        if (view != null) {
            if (fna.p == 1) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            view.setVisibility(i7);
        }
        a6 a6Var = this.e;
        FrameLayout frameLayout = this.d;
        FrameLayout frameLayout2 = this.h;
        sa9 sa9Var = this.Q;
        if (z) {
            if (fna.p == 0) {
                f3 = 29.0f;
                f4 = size / 2.0f;
            } else {
                f3 = 29.0f;
                f4 = size;
            }
            sa9Var.setTranslationX((f4 / 2.0f) - nm.M(f3));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            if (fna.p == 0) {
                i5 = size / 2;
            } else {
                i5 = size;
            }
            layoutParams.width = i5;
            layoutParams.height = nm.M(180.0f);
            int E = vs8.E(140.0f, i8, 2);
            if (fna.p == 0) {
                i6 = nm.M(40.0f);
            } else {
                i6 = 0;
            }
            layoutParams.topMargin = E + i6;
            frameLayout2.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams2.height = i8;
            int i9 = size / 2;
            layoutParams2.leftMargin = i9;
            layoutParams2.topMargin = nm.m;
            layoutParams2.width = i9;
            frameLayout.setLayoutParams(layoutParams2);
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) a6Var.getLayoutParams();
            layoutParams3.height = (M2 * 3) + nm.M(82.0f) + (M3 << 2);
            layoutParams3.width = (M3 * 3) + (M << 1);
            layoutParams3.gravity = 17;
            a6Var.setLayoutParams(layoutParams3);
            f = 82.0f;
        } else {
            sa9Var.setTranslationX((size / 2.0f) - nm.M(29.0f));
            int i10 = nm.m;
            if (nm.S1()) {
                if (size > nm.M(498.0f)) {
                    i3 = vs8.E(498.0f, size, 2);
                    size = nm.M(498.0f);
                } else {
                    i3 = 0;
                }
                f = 82.0f;
                if (i8 > nm.M(528.0f)) {
                    i10 = vs8.E(528.0f, i8, 2);
                    i8 = nm.M(528.0f);
                }
            } else {
                f = 82.0f;
                i3 = 0;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            int i11 = i8 / 3;
            if (fna.p == 0) {
                i4 = nm.M(40.0f);
            } else {
                i4 = 0;
            }
            layoutParams4.height = i11 + i4;
            layoutParams4.width = size;
            layoutParams4.topMargin = i10;
            layoutParams4.leftMargin = i3;
            frameLayout2.setTag(Integer.valueOf(i10));
            frameLayout2.setLayoutParams(layoutParams4);
            int i12 = layoutParams4.topMargin + layoutParams4.height;
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) a6Var.getLayoutParams();
            layoutParams5.height = (M2 * 3) + nm.M(f) + (M3 << 2);
            layoutParams5.width = (M3 * 3) + (M << 1);
            if (nm.S1()) {
                layoutParams5.gravity = 17;
            } else {
                layoutParams5.gravity = 49;
            }
            a6Var.setLayoutParams(layoutParams5);
            int i13 = i8 - layoutParams5.height;
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams6.leftMargin = i3;
            if (nm.S1()) {
                layoutParams6.topMargin = (i8 - i13) / 2;
            } else {
                layoutParams6.topMargin = i12;
            }
            layoutParams6.width = size;
            layoutParams6.height = -1;
            frameLayout.setLayoutParams(layoutParams6);
        }
        if (z) {
            f2 = 52.0f;
        } else {
            f2 = f;
        }
        int M4 = nm.M(f2);
        for (int i14 = 0; i14 < 12; i14++) {
            int i15 = 10;
            if (i14 != 0) {
                if (i14 == 10) {
                    i15 = 11;
                } else if (i14 == 11) {
                    i15 = 9;
                } else {
                    i15 = i14 - 1;
                }
            }
            FrameLayout frameLayout3 = (FrameLayout) this.f.get(i14);
            FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) frameLayout3.getLayoutParams();
            layoutParams7.topMargin = ((M3 + M2) * (i15 / 3)) + M4;
            layoutParams7.leftMargin = (M3 + M) * (i15 % 3);
            frameLayout3.setLayoutParams(layoutParams7);
        }
        super.onMeasure(i, i2);
    }

    public void setDelegate(y78 y78Var) {
        this.S = y78Var;
    }

    public void j() {
    }

    public void h(float f) {
    }
}
