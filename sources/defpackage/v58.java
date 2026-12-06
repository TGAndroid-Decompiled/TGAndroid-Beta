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
public class v58 extends FrameLayout implements ut7 {
    public static final int[] j0 = {2131296594, 2131296595, 2131296596, 2131296597, 2131296598, 2131296599, 2131296600, 2131296601, 2131296602, 2131296603, 2131296604, 2131296606};
    public final ImageView E;
    public final ImageView F;
    public final View G;
    public int H;
    public final m35 I;
    public final nm0 J;
    public Bitmap K;
    public Canvas L;
    public int M;
    public final g99 N;
    public final Rect O;
    public t58 P;
    public boolean Q;
    public AnimatorSet R;
    public AnimatorSet S;
    public ValueAnimator T;
    public jxa U;
    public final LinkedList V;
    public final LinkedList W;
    public Drawable a;
    public final ArrayList a0;
    public final FrameLayout b;
    public float b0;
    public final TextView c;
    public int c0;
    public final FrameLayout d;
    public final q97 d0;
    public final b6 e;
    public int e0;
    public final ArrayList f;
    public c26 f0;
    public boolean g0;
    public final FrameLayout h;
    public ValueAnimator h0;
    public final int[] i0;
    public final s58 n;
    public final EditTextBoldCursor r;
    public final q58 s;
    public final ku w;
    public final TextView x;
    public final TextView y;

    public v58(Context context) {
        super(context);
        int i;
        String M0 = fg6.M0(2131743447, null);
        int i2 = 0;
        this.H = 0;
        m35 m35Var = new m35();
        this.I = m35Var;
        nm0 nm0Var = new nm0(m35Var, m35Var, m35Var);
        this.J = nm0Var;
        qf9 qf9Var = new qf9(0, false);
        this.O = new Rect();
        this.V = new LinkedList();
        this.W = new LinkedList();
        this.a0 = new ArrayList();
        this.c0 = -12;
        this.d0 = new q97(this, (byte) 7);
        this.g0 = true;
        this.i0 = new int[2];
        setWillNotDraw(false);
        setVisibility(8);
        ku kuVar = new ku(this, context);
        this.w = kuVar;
        kuVar.setWillNotDraw(false);
        addView(kuVar, n0f.c(-1.0f, -1));
        nm0Var.h = new wqc(kuVar);
        nm0Var.i = kuVar;
        nm0Var.g = qf9Var;
        ?? imageView = new ImageView(context);
        this.N = imageView;
        imageView.f(2131624115, 58, 58, null);
        imageView.setAutoRepeat(false);
        addView((View) imageView, n0f.e(58, 58, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        kuVar.addView(frameLayout, n0f.c(-1.0f, -1));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 18.33f);
        textView.setGravity(1);
        textView.setTypeface(ul.o());
        textView.setAlpha(0.0f);
        TextView l = er8.l(frameLayout, textView, n0f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 128.0f), context);
        this.y = l;
        l.setTextColor(-1);
        l.setTextSize(1, 15.0f);
        l.setGravity(1);
        l.setVisibility(4);
        kuVar.addView(l, n0f.e(-2, -2, 17));
        q58 q58Var = new q58(this, context);
        this.s = q58Var;
        frameLayout.addView(q58Var, n0f.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 46.0f));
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
        editTextBoldCursor.setCursorSize(ul.M(32.0f));
        frameLayout.addView(editTextBoldCursor, n0f.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 0.0f));
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 16));
        editTextBoldCursor.addTextChangedListener(new fm6(this, (byte) 5));
        editTextBoldCursor.setCustomSelectionActionModeCallback(new f58((byte) 1));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setImageResource(2131232536);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackgroundResource(2131230884);
        frameLayout.addView(imageView2, n0f.d(60, 60.0f, 85, 0.0f, 0.0f, 10.0f, 4.0f));
        imageView2.setContentDescription(fg6.M0(2131751312, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final v58 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                LinkedList linkedList;
                v58 v58Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                boolean z3;
                boolean z4;
                byte b = r2;
                v58 v58Var2 = this.b;
                switch (b) {
                    case 0:
                        v58Var2.n(false);
                        return;
                    case 1:
                        v58Var2.b();
                        return;
                    default:
                        LinkedList linkedList4 = v58Var2.W;
                        LinkedList linkedList5 = v58Var2.V;
                        q58 q58Var2 = v58Var2.s;
                        if (v58Var2.g0 && !v58Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v58Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) q58Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    z = false;
                                    ArrayList arrayList2 = (ArrayList) q58Var2.b;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) q58Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            q58Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            if4.g(e, true);
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        int length = sb.length() - 1;
                                        if (length != 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        linkedList = linkedList4;
                                        int i4 = length;
                                        while (i4 < 4) {
                                            TextView textView2 = (TextView) arrayList2.get(i4);
                                            v58 v58Var3 = v58Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property4, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property3, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property2, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property5, q58Var2.c(i4)));
                                            } else {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                            }
                                            TextView textView3 = (TextView) arrayList.get(i4);
                                            if (textView3.getAlpha() != 0.0f) {
                                                float[] fArr = new float[i3];
                                                fArr[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property4, fArr));
                                                float[] fArr2 = new float[i3];
                                                fArr2[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property3, fArr2));
                                                float[] fArr3 = new float[i3];
                                                fArr3[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property2, fArr3));
                                                float[] fArr4 = new float[i3];
                                                fArr4[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property, fArr4));
                                                float[] fArr5 = new float[i3];
                                                fArr5[0] = q58Var2.c(i4);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr5));
                                            }
                                            i4++;
                                            linkedList5 = linkedList3;
                                            v58Var2 = v58Var3;
                                        }
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i5 = 0; i5 < length; i5++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), property5, q58Var2.c(i5)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), property5, q58Var2.c(i5)));
                                        }
                                        jg0 jg0Var = (jg0) q58Var2.f;
                                        if (jg0Var != null) {
                                            ul.r(jg0Var);
                                            q58Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) q58Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        q58Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) q58Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) q58Var2.e).addListener(new p58(q58Var2, (byte) 1));
                                        ((AnimatorSet) q58Var2.e).start();
                                        ((v58) q58Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            v58 v58Var4 = v58Var;
                            if (intValue != 11) {
                                Drawable drawable = v58Var4.a;
                                if (drawable instanceof em7) {
                                    em7 em7Var = (em7) drawable;
                                    em7Var.A = null;
                                    em7Var.z();
                                    float f = em7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            em7Var.y();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        em7Var.x(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            v58Var4.a(em7Var);
                                        } else {
                                            LinkedList linkedList6 = linkedList2;
                                            linkedList6.offer(new jw6(v58Var4, z3, em7Var, (byte) 7));
                                            LinkedList linkedList7 = linkedList;
                                            linkedList7.offer(Boolean.valueOf(z3));
                                            ?? arrayList4 = new ArrayList();
                                            ?? arrayList5 = new ArrayList();
                                            for (int i6 = z; i6 < linkedList6.size(); i6++) {
                                                Runnable runnable = (Runnable) linkedList6.get(i6);
                                                Boolean bool = (Boolean) linkedList7.get(i6);
                                                if (bool != null && bool.booleanValue() != z3) {
                                                    arrayList4.add(runnable);
                                                    arrayList5.add(Integer.valueOf((int) i6));
                                                }
                                            }
                                            int size = arrayList4.size();
                                            for (int i7 = z; i7 < size; i7++) {
                                                linkedList6.remove((Runnable) arrayList4.get(i7));
                                            }
                                            Collections.sort(arrayList5, new ir7((byte) 3));
                                            int size2 = arrayList5.size();
                                            for (int i8 = z; i8 < size2; i8++) {
                                                linkedList7.remove(((Integer) arrayList5.get(i8)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) q58Var2.d).length() == 4) {
                                v58Var4.n(z);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView3 = new ImageView(context);
        this.F = imageView3;
        imageView3.setImageResource(2131231195);
        imageView3.setScaleType(scaleType);
        imageView3.setBackgroundResource(2131230884);
        frameLayout.addView(imageView3, n0f.d(60, 60.0f, 83, 10.0f, 0.0f, 0.0f, 4.0f));
        imageView3.setContentDescription(fg6.M0(2131754877, null));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final v58 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                LinkedList linkedList;
                v58 v58Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                boolean z3;
                boolean z4;
                byte b = r2;
                v58 v58Var2 = this.b;
                switch (b) {
                    case 0:
                        v58Var2.n(false);
                        return;
                    case 1:
                        v58Var2.b();
                        return;
                    default:
                        LinkedList linkedList4 = v58Var2.W;
                        LinkedList linkedList5 = v58Var2.V;
                        q58 q58Var2 = v58Var2.s;
                        if (v58Var2.g0 && !v58Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v58Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) q58Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    z = false;
                                    ArrayList arrayList2 = (ArrayList) q58Var2.b;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) q58Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            q58Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            if4.g(e, true);
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        int length = sb.length() - 1;
                                        if (length != 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        linkedList = linkedList4;
                                        int i4 = length;
                                        while (i4 < 4) {
                                            TextView textView2 = (TextView) arrayList2.get(i4);
                                            v58 v58Var3 = v58Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property4, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property3, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property2, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property5, q58Var2.c(i4)));
                                            } else {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                            }
                                            TextView textView3 = (TextView) arrayList.get(i4);
                                            if (textView3.getAlpha() != 0.0f) {
                                                float[] fArr = new float[i3];
                                                fArr[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property4, fArr));
                                                float[] fArr2 = new float[i3];
                                                fArr2[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property3, fArr2));
                                                float[] fArr3 = new float[i3];
                                                fArr3[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property2, fArr3));
                                                float[] fArr4 = new float[i3];
                                                fArr4[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property, fArr4));
                                                float[] fArr5 = new float[i3];
                                                fArr5[0] = q58Var2.c(i4);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr5));
                                            }
                                            i4++;
                                            linkedList5 = linkedList3;
                                            v58Var2 = v58Var3;
                                        }
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i5 = 0; i5 < length; i5++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), property5, q58Var2.c(i5)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), property5, q58Var2.c(i5)));
                                        }
                                        jg0 jg0Var = (jg0) q58Var2.f;
                                        if (jg0Var != null) {
                                            ul.r(jg0Var);
                                            q58Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) q58Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        q58Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) q58Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) q58Var2.e).addListener(new p58(q58Var2, (byte) 1));
                                        ((AnimatorSet) q58Var2.e).start();
                                        ((v58) q58Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            v58 v58Var4 = v58Var;
                            if (intValue != 11) {
                                Drawable drawable = v58Var4.a;
                                if (drawable instanceof em7) {
                                    em7 em7Var = (em7) drawable;
                                    em7Var.A = null;
                                    em7Var.z();
                                    float f = em7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            em7Var.y();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        em7Var.x(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            v58Var4.a(em7Var);
                                        } else {
                                            LinkedList linkedList6 = linkedList2;
                                            linkedList6.offer(new jw6(v58Var4, z3, em7Var, (byte) 7));
                                            LinkedList linkedList7 = linkedList;
                                            linkedList7.offer(Boolean.valueOf(z3));
                                            ?? arrayList4 = new ArrayList();
                                            ?? arrayList5 = new ArrayList();
                                            for (int i6 = z; i6 < linkedList6.size(); i6++) {
                                                Runnable runnable = (Runnable) linkedList6.get(i6);
                                                Boolean bool = (Boolean) linkedList7.get(i6);
                                                if (bool != null && bool.booleanValue() != z3) {
                                                    arrayList4.add(runnable);
                                                    arrayList5.add(Integer.valueOf((int) i6));
                                                }
                                            }
                                            int size = arrayList4.size();
                                            for (int i7 = z; i7 < size; i7++) {
                                                linkedList6.remove((Runnable) arrayList4.get(i7));
                                            }
                                            Collections.sort(arrayList5, new ir7((byte) 3));
                                            int size2 = arrayList5.size();
                                            for (int i8 = z; i8 < size2; i8++) {
                                                linkedList7.remove(((Integer) arrayList5.get(i8)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) q58Var2.d).length() == 4) {
                                v58Var4.n(z);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        View view = new View(context);
        this.G = view;
        view.setBackgroundColor(822083583);
        frameLayout.addView(view, n0f.a(-1.0f, 1.0f / ul.p, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        kuVar.addView(frameLayout2, n0f.e(-1, -1, 51));
        b6 b6Var = new b6(context, (byte) 22);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout2.addView(b6Var, n0f.e(-2, -2, 17));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b = frameLayout3;
        b6Var.addView(frameLayout3, n0f.e(-2, -2, 49));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(ul.o());
        textView2.setTextColor(-1);
        textView2.setText(M0);
        TextView l2 = er8.l(frameLayout3, textView2, n0f.d(-2, -2.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f), context);
        this.c = l2;
        l2.setTextSize(1, 14.0f);
        l2.setTextColor(-1);
        l2.setText((CharSequence) null);
        frameLayout3.addView(l2, n0f.d(-2, -2.0f, 49, 0.0f, 23.0f, 0.0f, 0.0f));
        this.f = new ArrayList(10);
        while (true) {
            if (i2 >= 12) {
                break;
            }
            s58 s58Var = new s58(context);
            b7f.b(s58Var, 0.15f, 1.5f);
            s58Var.setTag(Integer.valueOf(i2));
            int[] iArr = j0;
            if (i2 == 11) {
                s58Var.setBackground(f(s58Var));
                int M = ul.M(30.0f);
                s58Var.setForeground(svb.i0(M, M, M, M, 0, 654311423, 654311423));
                s58Var.setImage(2131231106);
                s58Var.setOnLongClickListener(new rt(this, (byte) 7));
                s58Var.setContentDescription(fg6.M0(2131754916, null));
                s58Var.setNextFocusForwardId(2131296594);
                s58Var.setAccessibilityTraversalBefore(2131296594);
            } else if (i2 == 10) {
                this.n = s58Var;
                s58Var.setBackground(f(s58Var));
                int M2 = ul.M(30.0f);
                s58Var.setForeground(svb.i0(M2, M2, M2, M2, 0, 654311423, 654311423));
                s58Var.setContentDescription(fg6.M0(2131754877, null));
                s58Var.setImage(2131231195);
                s58Var.setNextFocusForwardId(2131296595);
                s58Var.setAccessibilityTraversalBefore(2131296595);
            } else {
                s58Var.setBackground(f(s58Var));
                int M3 = ul.M(30.0f);
                s58Var.setForeground(svb.i0(M3, M3, M3, M3, 0, 654311423, 654311423));
                s58Var.setContentDescription(i2 + "");
                s58Var.setNum(i2);
                if (i2 == 0) {
                    s58Var.setNextFocusForwardId(2131296604);
                    s58Var.setAccessibilityTraversalBefore(2131296604);
                } else if (i2 == 9) {
                    if (g()) {
                        s58Var.setNextFocusForwardId(2131296606);
                        s58Var.setAccessibilityTraversalBefore(2131296606);
                    } else {
                        s58Var.setNextFocusForwardId(2131296594);
                        s58Var.setAccessibilityTraversalBefore(2131296594);
                    }
                } else {
                    int i3 = iArr[i2 + 1];
                    s58Var.setNextFocusForwardId(i3);
                    s58Var.setAccessibilityTraversalBefore(i3);
                }
            }
            s58Var.setId(iArr[i2]);
            s58Var.setOnClickListener(new View.OnClickListener(this) {
                public final v58 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    LinkedList linkedList;
                    v58 v58Var;
                    LinkedList linkedList2;
                    boolean z;
                    boolean z2;
                    LinkedList linkedList3;
                    int i32;
                    boolean z3;
                    boolean z4;
                    byte b = r2;
                    v58 v58Var2 = this.b;
                    switch (b) {
                        case 0:
                            v58Var2.n(false);
                            return;
                        case 1:
                            v58Var2.b();
                            return;
                        default:
                            LinkedList linkedList4 = v58Var2.W;
                            LinkedList linkedList5 = v58Var2.V;
                            q58 q58Var2 = v58Var2.s;
                            if (v58Var2.g0 && !v58Var2.Q) {
                                int intValue = ((Integer) view2.getTag()).intValue();
                                switch (intValue) {
                                    case 0:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q58Var2.a("0");
                                        z2 = z;
                                        break;
                                    case 1:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q58Var2.a("1");
                                        z2 = z;
                                        break;
                                    case 2:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q58Var2.a("2");
                                        z2 = z;
                                        break;
                                    case 3:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q58Var2.a("3");
                                        z2 = z;
                                        break;
                                    case 4:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q58Var2.a("4");
                                        z2 = z;
                                        break;
                                    case 5:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q58Var2.a("5");
                                        z2 = z;
                                        break;
                                    case 6:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q58Var2.a("6");
                                        z2 = z;
                                        break;
                                    case 7:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q58Var2.a("7");
                                        z2 = z;
                                        break;
                                    case 8:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q58Var2.a("8");
                                        z2 = z;
                                        break;
                                    case 9:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q58Var2.a("9");
                                        z2 = z;
                                        break;
                                    case 10:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        v58Var.b();
                                        z2 = z;
                                        break;
                                    case 11:
                                        ArrayList arrayList = (ArrayList) q58Var2.c;
                                        Property property = View.TRANSLATION_Y;
                                        Property property2 = View.ALPHA;
                                        Property property3 = View.SCALE_Y;
                                        Property property4 = View.SCALE_X;
                                        z = false;
                                        ArrayList arrayList2 = (ArrayList) q58Var2.b;
                                        Property property5 = View.TRANSLATION_X;
                                        StringBuilder sb = (StringBuilder) q58Var2.d;
                                        if (sb.length() == 0) {
                                            linkedList = linkedList4;
                                            v58Var = v58Var2;
                                            linkedList2 = linkedList5;
                                            z2 = z;
                                            break;
                                        } else {
                                            try {
                                                q58Var2.performHapticFeedback(3);
                                            } catch (Exception e) {
                                                if4.g(e, true);
                                            }
                                            ArrayList arrayList3 = new ArrayList();
                                            int length = sb.length() - 1;
                                            if (length != 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            linkedList = linkedList4;
                                            int i4 = length;
                                            while (i4 < 4) {
                                                TextView textView22 = (TextView) arrayList2.get(i4);
                                                v58 v58Var3 = v58Var2;
                                                if (textView22.getAlpha() != 0.0f) {
                                                    linkedList3 = linkedList5;
                                                    i32 = 1;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property4, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property3, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property2, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property5, q58Var2.c(i4)));
                                                } else {
                                                    linkedList3 = linkedList5;
                                                    i32 = 1;
                                                }
                                                TextView textView3 = (TextView) arrayList.get(i4);
                                                if (textView3.getAlpha() != 0.0f) {
                                                    float[] fArr = new float[i32];
                                                    fArr[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property4, fArr));
                                                    float[] fArr2 = new float[i32];
                                                    fArr2[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property3, fArr2));
                                                    float[] fArr3 = new float[i32];
                                                    fArr3[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property2, fArr3));
                                                    float[] fArr4 = new float[i32];
                                                    fArr4[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property, fArr4));
                                                    float[] fArr5 = new float[i32];
                                                    fArr5[0] = q58Var2.c(i4);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr5));
                                                }
                                                i4++;
                                                linkedList5 = linkedList3;
                                                v58Var2 = v58Var3;
                                            }
                                            v58Var = v58Var2;
                                            linkedList2 = linkedList5;
                                            if (length == 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            for (int i5 = 0; i5 < length; i5++) {
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), property5, q58Var2.c(i5)));
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), property5, q58Var2.c(i5)));
                                            }
                                            jg0 jg0Var = (jg0) q58Var2.f;
                                            if (jg0Var != null) {
                                                ul.r(jg0Var);
                                                q58Var2.f = null;
                                            }
                                            AnimatorSet animatorSet = (AnimatorSet) q58Var2.e;
                                            if (animatorSet != null) {
                                                animatorSet.cancel();
                                            }
                                            AnimatorSet animatorSet2 = new AnimatorSet();
                                            q58Var2.e = animatorSet2;
                                            animatorSet2.setDuration(150L);
                                            ((AnimatorSet) q58Var2.e).playTogether(arrayList3);
                                            ((AnimatorSet) q58Var2.e).addListener(new p58(q58Var2, (byte) 1));
                                            ((AnimatorSet) q58Var2.e).start();
                                            ((v58) q58Var2.h).e();
                                            z2 = true;
                                            break;
                                        }
                                    default:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        z2 = z;
                                        break;
                                }
                                v58 v58Var4 = v58Var;
                                if (intValue != 11) {
                                    Drawable drawable = v58Var4.a;
                                    if (drawable instanceof em7) {
                                        em7 em7Var = (em7) drawable;
                                        em7Var.A = null;
                                        em7Var.z();
                                        float f = em7Var.f;
                                        if (intValue == 10) {
                                            if (z2) {
                                                em7Var.y();
                                                z4 = true;
                                            } else {
                                                z4 = z;
                                            }
                                            z3 = z;
                                        } else {
                                            z3 = true;
                                            em7Var.x(true);
                                            z4 = true;
                                        }
                                        if (z4) {
                                            if (f >= 1.0f) {
                                                v58Var4.a(em7Var);
                                            } else {
                                                LinkedList linkedList6 = linkedList2;
                                                linkedList6.offer(new jw6(v58Var4, z3, em7Var, (byte) 7));
                                                LinkedList linkedList7 = linkedList;
                                                linkedList7.offer(Boolean.valueOf(z3));
                                                ?? arrayList4 = new ArrayList();
                                                ?? arrayList5 = new ArrayList();
                                                for (int i6 = z; i6 < linkedList6.size(); i6++) {
                                                    Runnable runnable = (Runnable) linkedList6.get(i6);
                                                    Boolean bool = (Boolean) linkedList7.get(i6);
                                                    if (bool != null && bool.booleanValue() != z3) {
                                                        arrayList4.add(runnable);
                                                        arrayList5.add(Integer.valueOf((int) i6));
                                                    }
                                                }
                                                int size = arrayList4.size();
                                                for (int i7 = z; i7 < size; i7++) {
                                                    linkedList6.remove((Runnable) arrayList4.get(i7));
                                                }
                                                Collections.sort(arrayList5, new ir7((byte) 3));
                                                int size2 = arrayList5.size();
                                                for (int i8 = z; i8 < size2; i8++) {
                                                    linkedList7.remove(((Integer) arrayList5.get(i8)).intValue());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (((StringBuilder) q58Var2.d).length() == 4) {
                                    v58Var4.n(z);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            });
            this.f.add(s58Var);
            i2++;
        }
        for (i = 11; i >= 0; i--) {
            this.e.addView((FrameLayout) this.f.get(i), n0f.e(60, 60, 51));
        }
        c();
    }

    public final void a(em7 em7Var) {
        jxa jxaVar = this.U;
        if (jxaVar != null && jxaVar.f) {
            jxaVar.d();
        }
        ao4 ao4Var = new ao4(0.0f);
        em7Var.A = new sq6(ao4Var, (byte) 29);
        em7Var.z();
        jxa jxaVar2 = new jxa(ao4Var);
        jxaVar2.m = iq1.l(100.0f, 300.0f, 1.0f);
        this.U = jxaVar2;
        jxaVar2.a(new b31(this, em7Var, (byte) 4));
        this.U.b(new l20(em7Var, (byte) 9));
        this.U.h();
    }

    public final void b() {
        Activity X;
        x58 x58Var;
        if (!this.Q && (X = ul.X(getContext())) != null && this.n.getVisibility() == 0 && !a.x) {
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                ArrayList arrayList = launchActivity.A0;
                if (arrayList.isEmpty() && (x58Var = launchActivity.z0) != null) {
                    if (this != x58Var.b) {
                        return;
                    }
                } else if (f10.g(1, arrayList) != this) {
                    return;
                }
            }
            try {
                if (new jk0(new ik0(getContext(), (byte) 0)).a(15) == 0 && yte.d() && !yte.a()) {
                    mhd mhdVar = new mhd(LaunchActivity.H1, js.g(getContext()), new vp0(this, (byte) 1));
                    mk0 mk0Var = new mk0();
                    mk0Var.a = fg6.M0(2131743447, null);
                    mk0Var.c = fg6.M0(2131743389, null);
                    mk0Var.d = (byte) 15;
                    mhdVar.q(mk0Var.a(), null);
                    o(false);
                }
            } catch (Exception e) {
                if4.g(e, true);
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
        s58 s58Var = this.n;
        s58Var.setVisibility(i);
        if (fma.q == 1) {
            this.F.setVisibility(s58Var.getVisibility());
        }
        if (fma.q == 1) {
            i2 = 2131751074;
        } else if (g) {
            i2 = 2131751075;
        } else {
            i2 = 2131751076;
        }
        this.c.setText(fg6.M0(i2, null));
    }

    public final void d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > fma.t) {
            long j = fma.s - (elapsedRealtime - fma.t);
            fma.s = j;
            if (j < 0) {
                fma.s = 0L;
            }
        }
        fma.t = elapsedRealtime;
        fma.x();
        long j2 = fma.s;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        EditTextBoldCursor editTextBoldCursor = this.r;
        FrameLayout frameLayout = this.h;
        q97 q97Var = this.d0;
        TextView textView = this.y;
        if (i > 0) {
            int max = Math.max(1, (int) Math.ceil(j2 / 1000.0d));
            if (max != this.e0) {
                textView.setText(fg6.a0(null, null, 2131743632, fg6.G(max, "Seconds", new Object[0])));
                this.e0 = max;
            }
            if (textView.getVisibility() != 0) {
                textView.setVisibility(0);
                frameLayout.setVisibility(4);
                o(false);
                ul.v1(editTextBoldCursor);
            }
            ul.r(q97Var);
            ul.f3(q97Var, 100L);
            return;
        }
        ul.r(q97Var);
        if (textView.getVisibility() == 0) {
            textView.setVisibility(4);
            frameLayout.setVisibility(0);
            o(true);
            if (fma.q == 1) {
                ul.G3(editTextBoldCursor);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.S1) {
            c();
            if (((Boolean) objArr[0]).booleanValue() && fma.w) {
                b();
            }
        } else if (i == yt7.q0 && objArr[0] != this) {
            setVisibility(8);
            j();
        }
    }

    public final void e() {
        boolean z;
        float f;
        float f2;
        q58 q58Var = this.s;
        if (q58Var != null && ((StringBuilder) q58Var.d).length() <= 0) {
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
            er8.t(scaleX.scaleY(f3), n63.h, 320L);
        }
    }

    public final u58 f(s58 s58Var) {
        rm0 rm0Var = new rm0(null);
        rm0Var.e = new ts7((byte) 24);
        if (Build.VERSION.SDK_INT < 29) {
            rm0Var.d(1308622847, 1308622847);
            rm0Var.c(452984831, 452984831);
            float O = ul.O(1.0f);
            float O2 = ul.O(0.6666667f);
            rm0Var.f = O;
            rm0Var.h = O2;
        }
        lm0 c = this.J.c(s58Var, rm0Var, true);
        c.s(ul.M(30.0f));
        return new u58(c);
    }

    public final boolean g() {
        if (ul.X(getContext()) != null && fma.C) {
            try {
                Context context = a.b;
                if (jl4.b(context) && jl4.a(context) && yte.d()) {
                    if (!yte.a()) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                if4.g(th, true);
            }
        }
        return false;
    }

    public final boolean i() {
        c26 c26Var = this.f0;
        if (c26Var != null && c26Var.c()) {
            ul.v1(this.r);
            return false;
        }
        return true;
    }

    public final void k() {
        ul.r(this.d0);
    }

    public final void l() {
        if (!this.Q) {
            d();
            if (this.y.getVisibility() != 0) {
                if (fma.q == 1) {
                    EditTextBoldCursor editTextBoldCursor = this.r;
                    if (editTextBoldCursor != null) {
                        editTextBoldCursor.requestFocus();
                        ul.G3(editTextBoldCursor);
                    }
                    ul.f3(new h58(this, (byte) 0), 200L);
                }
                b();
            }
        }
    }

    public final void m(boolean z, int i, int i2, uh5 uh5Var) {
        View currentFocus;
        boolean z2;
        bf0 bf0Var;
        int i3;
        int i4;
        if (getVisibility() != 0) {
            this.Q = false;
        }
        c();
        d();
        Activity X = ul.X(getContext());
        int i5 = fma.q;
        TextView textView = this.y;
        EditTextBoldCursor editTextBoldCursor = this.r;
        if (i5 == 1) {
            if (!z && textView.getVisibility() != 0 && editTextBoldCursor != null) {
                editTextBoldCursor.requestFocus();
                ul.G3(editTextBoldCursor);
            }
        } else if (X != null && (currentFocus = X.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
            ul.v1(X.getCurrentFocus());
        }
        if (getVisibility() == 0) {
            return;
        }
        setTranslationY(0.0f);
        this.a = null;
        boolean z3 = svb.r0() instanceof em7;
        ku kuVar = this.w;
        if (z3) {
            z2 = !svb.I.o();
            this.a = svb.r0();
            kuVar.setBackgroundColor(-1090519040);
        } else {
            if (svb.V && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(svb.J0()) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(svb.J0())) {
                mvb mvbVar = svb.I.j0;
                if (mvbVar != null && (i3 = mvbVar.d) != 0 && (i4 = mvbVar.e) != 0) {
                    bf0Var = new bf0(bf0.c(mvbVar.h), new int[]{i3, i4});
                } else {
                    bf0Var = null;
                }
                this.a = bf0Var;
                if (bf0Var == null) {
                    this.a = svb.r0();
                }
                if (this.a instanceof bf0) {
                    kuVar.setBackgroundColor(570425344);
                } else {
                    kuVar.setBackgroundColor(-1090519040);
                }
            } else {
                if (!"d".equals(svb.J0())) {
                    String J0 = svb.J0();
                    if (!svb.i0 && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(J0) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(J0)) {
                        Drawable r0 = svb.r0();
                        this.a = r0;
                        if (r0 instanceof bf0) {
                            kuVar.setBackgroundColor(570425344);
                        } else if (r0 != null) {
                            kuVar.setBackgroundColor(-1090519040);
                        } else {
                            kuVar.setBackgroundColor(-11436898);
                        }
                    }
                }
                kuVar.setBackgroundColor(-11436898);
            }
            z2 = false;
        }
        Drawable drawable = this.a;
        if (drawable instanceof em7) {
            em7 em7Var = (em7) drawable;
            int[] iArr = em7Var.a;
            if (z2) {
                int[] iArr2 = new int[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    iArr2[i6] = svb.a(0.14f, 0.0f, iArr[i6]);
                }
                iArr = iArr2;
            }
            this.a = new em7(false, iArr[0], iArr[1], iArr[2], iArr[3]);
            if (em7Var.t != null && em7Var.s < 0) {
                kuVar.setBackgroundColor(2130706432);
            } else {
                kuVar.setBackgroundColor(570425344);
            }
            ((em7) this.a).s(kuVar);
        }
        this.x.setText(fg6.M0(2131754217, null));
        int i7 = fma.q;
        ImageView imageView = this.F;
        ImageView imageView2 = this.E;
        b6 b6Var = this.e;
        q58 q58Var = this.s;
        if (i7 == 0) {
            if (textView.getVisibility() != 0) {
                b6Var.setVisibility(0);
            }
            editTextBoldCursor.setVisibility(8);
            q58Var.setVisibility(0);
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
        } else if (i7 == 1) {
            editTextBoldCursor.setFilters(new InputFilter[0]);
            editTextBoldCursor.setInputType(129);
            b6Var.setVisibility(8);
            editTextBoldCursor.setFocusable(true);
            editTextBoldCursor.setFocusableInTouchMode(true);
            editTextBoldCursor.setVisibility(0);
            q58Var.setVisibility(8);
            imageView2.setVisibility(0);
            imageView.setVisibility(this.n.getVisibility());
        }
        setVisibility(0);
        editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor.setText("");
        q58Var.b(false);
        if (z) {
            setAlpha(0.0f);
            getViewTreeObserver().addOnGlobalLayoutListener(new o58(this, i, i2, uh5Var));
            requestLayout();
        } else {
            setAlpha(1.0f);
            this.b0 = 1.0f;
            h(1.0f);
            g99 g99Var = this.N;
            g99Var.setScaleX(1.0f);
            g99Var.setScaleY(1.0f);
            g99Var.i();
            g99Var.getAnimatedDrawable().J(38, false, false);
            if (uh5Var != null) {
                uh5Var.run();
            }
        }
        setOnTouchListener(new i12((byte) 15));
    }

    public final void n(boolean z) {
        String str;
        if (!this.Q && getVisibility() == 0) {
            EditTextBoldCursor editTextBoldCursor = this.r;
            if (!z) {
                if (fma.s <= 0) {
                    int i = fma.q;
                    q58 q58Var = this.s;
                    if (i == 0) {
                        str = ((StringBuilder) q58Var.d).toString();
                    } else if (i != 1) {
                        str = "";
                    } else {
                        str = editTextBoldCursor.getText().toString();
                    }
                    int length = str.length();
                    FrameLayout frameLayout = this.b;
                    by0 by0Var = by0.NOTIFICATION_ERROR;
                    if (length == 0) {
                        by0Var.a();
                        int i2 = -this.c0;
                        this.c0 = i2;
                        ul.C3(i2, frameLayout, null);
                        return;
                    } else if (!fma.g(str)) {
                        fma.r();
                        if (fma.s > 0) {
                            d();
                        }
                        editTextBoldCursor.setText("");
                        q58Var.b(true);
                        by0Var.a();
                        int i3 = -this.c0;
                        this.c0 = i3;
                        ul.C3(i3, frameLayout, null);
                        Drawable drawable = this.a;
                        if (drawable instanceof em7) {
                            em7 em7Var = (em7) drawable;
                            LinkedList linkedList = this.V;
                            linkedList.clear();
                            LinkedList linkedList2 = this.W;
                            linkedList2.clear();
                            jxa jxaVar = this.U;
                            if (jxaVar != null && jxaVar.f) {
                                linkedList.offer(new cm7(em7Var, (byte) 2));
                                linkedList2.offer(Boolean.FALSE);
                                return;
                            }
                            em7Var.o(true);
                            return;
                        }
                        return;
                    }
                } else {
                    return;
                }
            }
            this.Q = true;
            k();
            fma.u = 0;
            editTextBoldCursor.clearFocus();
            ul.v1(editTextBoldCursor);
            if (yte.d() && yte.a()) {
                try {
                    yte.c().deleteEntry("tmessages_passcode");
                } catch (KeyStoreException e) {
                    if4.g(e, true);
                }
                yte.c = null;
                yte.b(false);
            }
            fma.w = false;
            fma.x();
            yt7.e().k(yt7.p0, new Object[0]);
            setOnTouchListener(null);
            t58 t58Var = this.P;
            if (t58Var != null) {
                t58Var.h(this);
            }
            AnimatorSet animatorSet = this.R;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.R = null;
            }
            AnimatorSet animatorSet2 = this.S;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
                this.S = null;
            }
            g99 g99Var = this.N;
            g99Var.getAnimatedDrawable().L(71);
            g99Var.getAnimatedDrawable().J(37, false, false);
            g99Var.d();
            ul.e3(new h58(this, (byte) 1));
        }
    }

    public final void o(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.h0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.g0 = z;
        float alpha = this.e.getAlpha();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f);
        this.h0 = ofFloat;
        ofFloat.addUpdateListener(new i58(this, (byte) 1));
        this.h0.addListener(new oi4((byte) 19, this, z));
        this.h0.setInterpolator(n63.h);
        this.h0.setDuration(320L);
        this.h0.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.e().b(this, yt7.S1);
        yt7.e().b(this, yt7.q0);
        if (this.f0 == null && (getParent() instanceof View)) {
            this.f0 = new c26((View) getParent(), false, new cn7(this, (byte) 8));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
        this.Q = true;
        AnimatorSet animatorSet = this.R;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.S;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        ValueAnimator valueAnimator = this.T;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.T.cancel();
            this.T = null;
        }
        yt7.e().n(this, yt7.S1);
        yt7.e().n(this, yt7.q0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        View rootView = getRootView();
        int height = (rootView.getHeight() - ul.m) - ul.q1(rootView);
        Rect rect = this.O;
        getWindowVisibleDisplayFrame(rect);
        this.H = height - (rect.bottom - rect.top);
        if (fma.q == 1 && (ul.Q1() || getContext().getResources().getConfiguration().orientation != 2)) {
            FrameLayout frameLayout = this.h;
            if (frameLayout.getTag() != null) {
                i5 = ((Integer) frameLayout.getTag()).intValue();
            } else {
                i5 = 0;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams.topMargin = ((i5 + layoutParams.height) - (this.H / 2)) - ul.m;
            frameLayout.setLayoutParams(layoutParams);
        }
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.x;
        int[] iArr = this.i0;
        textView.getLocationInWindow(iArr);
        boolean Q1 = ul.Q1();
        g99 g99Var = this.N;
        if (!Q1 && getContext().getResources().getConfiguration().orientation == 2) {
            int M = iArr[1] - ul.M(100.0f);
            this.M = M;
            g99Var.setTranslationY(M);
            return;
        }
        int M2 = iArr[1] - ul.M(100.0f);
        this.M = M2;
        g99Var.setTranslationY(M2);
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
        int i8 = ul.q.y;
        int M = ul.M(28.0f);
        int M2 = ul.M(16.0f);
        int M3 = ul.M(60.0f);
        if (!ul.Q1() && getContext().getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        View view = this.G;
        if (view != null) {
            if (fma.q == 1) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            view.setVisibility(i7);
        }
        b6 b6Var = this.e;
        FrameLayout frameLayout = this.d;
        FrameLayout frameLayout2 = this.h;
        g99 g99Var = this.N;
        if (z) {
            if (fma.q == 0) {
                f3 = 29.0f;
                f4 = size / 2.0f;
            } else {
                f3 = 29.0f;
                f4 = size;
            }
            g99Var.setTranslationX((f4 / 2.0f) - ul.M(f3));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            if (fma.q == 0) {
                i5 = size / 2;
            } else {
                i5 = size;
            }
            layoutParams.width = i5;
            layoutParams.height = ul.M(180.0f);
            int E = er8.E(140.0f, i8, 2);
            if (fma.q == 0) {
                i6 = ul.M(40.0f);
            } else {
                i6 = 0;
            }
            layoutParams.topMargin = E + i6;
            frameLayout2.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams2.height = i8;
            int i9 = size / 2;
            layoutParams2.leftMargin = i9;
            layoutParams2.topMargin = ul.m;
            layoutParams2.width = i9;
            frameLayout.setLayoutParams(layoutParams2);
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams3.height = (M2 * 3) + ul.M(82.0f) + (M3 << 2);
            layoutParams3.width = (M3 * 3) + (M << 1);
            layoutParams3.gravity = 17;
            b6Var.setLayoutParams(layoutParams3);
            f = 82.0f;
        } else {
            g99Var.setTranslationX((size / 2.0f) - ul.M(29.0f));
            int i10 = ul.m;
            if (ul.Q1()) {
                if (size > ul.M(498.0f)) {
                    i3 = er8.E(498.0f, size, 2);
                    size = ul.M(498.0f);
                } else {
                    i3 = 0;
                }
                f = 82.0f;
                if (i8 > ul.M(528.0f)) {
                    i10 = er8.E(528.0f, i8, 2);
                    i8 = ul.M(528.0f);
                }
            } else {
                f = 82.0f;
                i3 = 0;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            int i11 = i8 / 3;
            if (fma.q == 0) {
                i4 = ul.M(40.0f);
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
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams5.height = (M2 * 3) + ul.M(f) + (M3 << 2);
            layoutParams5.width = (M3 * 3) + (M << 1);
            if (ul.Q1()) {
                layoutParams5.gravity = 17;
            } else {
                layoutParams5.gravity = 49;
            }
            b6Var.setLayoutParams(layoutParams5);
            int i13 = i8 - layoutParams5.height;
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams6.leftMargin = i3;
            if (ul.Q1()) {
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
        int M4 = ul.M(f2);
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

    public void setDelegate(t58 t58Var) {
        this.P = t58Var;
    }

    public void h(float f) {
    }

    public void j() {
    }
}
