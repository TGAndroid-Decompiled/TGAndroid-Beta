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
public class vf8 extends FrameLayout implements a38 {
    public static final int[] m0 = {2131296594, 2131296595, 2131296596, 2131296597, 2131296598, 2131296599, 2131296600, 2131296601, 2131296602, 2131296603, 2131296604, 2131296606};
    public final ImageView H;
    public final ImageView I;
    public final View J;
    public int K;
    public final ab5 L;
    public final go0 M;
    public Bitmap N;
    public Canvas O;
    public int P;
    public final tj9 Q;
    public final Rect R;
    public tf8 S;
    public boolean T;
    public AnimatorSet U;
    public AnimatorSet V;
    public ValueAnimator W;
    public Drawable a;
    public z8b a0;
    public final FrameLayout b;
    public final LinkedList b0;
    public final TextView c;
    public final LinkedList c0;
    public final FrameLayout d;
    public final ArrayList d0;
    public final b6 e;
    public float e0;
    public final ArrayList f;
    public int f0;
    public final ak7 g0;
    public final FrameLayout h;
    public int h0;
    public ka6 i0;
    public boolean j0;
    public ValueAnimator k0;
    public final int[] l0;
    public final sf8 n;
    public final EditTextBoldCursor r;
    public final qf8 s;
    public final pga w;
    public final TextView x;
    public final TextView y;

    public vf8(Context context) {
        super(context);
        int i;
        String M0 = qo6.M0(2131743299, null);
        int i2 = 0;
        this.K = 0;
        ab5 ab5Var = new ab5();
        this.L = ab5Var;
        go0 go0Var = new go0(ab5Var, ab5Var, ab5Var);
        this.M = go0Var;
        bq9 bq9Var = new bq9(0, false);
        this.R = new Rect();
        this.b0 = new LinkedList();
        this.c0 = new LinkedList();
        this.d0 = new ArrayList();
        this.f0 = -12;
        this.g0 = new ak7(this, (byte) 6);
        this.j0 = true;
        this.l0 = new int[2];
        setWillNotDraw(false);
        setVisibility(8);
        pga pgaVar = new pga(this, context);
        this.w = pgaVar;
        pgaVar.setWillNotDraw(false);
        addView(pgaVar, tzg.c(-1.0f, -1));
        go0Var.h = new ipe(pgaVar);
        go0Var.i = pgaVar;
        go0Var.g = bq9Var;
        ?? imageView = new ImageView(context);
        this.Q = imageView;
        imageView.f(2131624132, 58, 58, null);
        imageView.setAutoRepeat(false);
        addView((View) imageView, tzg.e(58, 58, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        pgaVar.addView(frameLayout, tzg.c(-1.0f, -1));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 18.33f);
        textView.setGravity(1);
        textView.setTypeface(an.o());
        textView.setAlpha(0.0f);
        TextView m = g19.m(frameLayout, textView, tzg.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 128.0f), context);
        this.y = m;
        m.setTextColor(-1);
        m.setTextSize(1, 15.0f);
        m.setGravity(1);
        m.setVisibility(4);
        pgaVar.addView(m, tzg.e(-2, -2, 17));
        qf8 qf8Var = new qf8(this, context);
        this.s = qf8Var;
        frameLayout.addView(qf8Var, tzg.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 46.0f));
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
        editTextBoldCursor.setCursorSize(an.M(32.0f));
        frameLayout.addView(editTextBoldCursor, tzg.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 0.0f));
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 19));
        editTextBoldCursor.addTextChangedListener(new is6(this, (byte) 8));
        editTextBoldCursor.setCustomSelectionActionModeCallback(new gf8((byte) 1));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setImageResource(2131232543);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackgroundResource(2131230885);
        frameLayout.addView(imageView2, tzg.d(60, 60.0f, 85, 0.0f, 0.0f, 10.0f, 4.0f));
        imageView2.setContentDescription(qo6.M0(2131751277, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final vf8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                LinkedList linkedList;
                vf8 vf8Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                int i4;
                boolean z3;
                boolean z4;
                byte b = r2;
                vf8 vf8Var2 = this.b;
                switch (b) {
                    case 0:
                        vf8Var2.n(false);
                        return;
                    case 1:
                        vf8Var2.b();
                        return;
                    default:
                        LinkedList linkedList4 = vf8Var2.c0;
                        LinkedList linkedList5 = vf8Var2.b0;
                        qf8 qf8Var2 = vf8Var2.s;
                        if (vf8Var2.j0 && !vf8Var2.T) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            int i5 = 4;
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qf8Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qf8Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qf8Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qf8Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qf8Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qf8Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qf8Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qf8Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qf8Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qf8Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    vf8Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) qf8Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    ArrayList arrayList2 = (ArrayList) qf8Var2.b;
                                    z = false;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) qf8Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        vf8Var = vf8Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            qf8Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            mk4.g(e, true);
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
                                            vf8 vf8Var3 = vf8Var2;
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
                                                fArr5[0] = qf8Var2.c(i7);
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
                                                fArr10[0] = qf8Var2.c(i7);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr10));
                                            } else {
                                                i4 = i7;
                                            }
                                            i7 = i4 + 1;
                                            linkedList5 = linkedList3;
                                            vf8Var2 = vf8Var3;
                                            i5 = 4;
                                            i6 = 1;
                                        }
                                        vf8Var = vf8Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i8 = 0; i8 < length; i8++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), property5, qf8Var2.c(i8)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), property5, qf8Var2.c(i8)));
                                        }
                                        yh0 yh0Var = (yh0) qf8Var2.f;
                                        if (yh0Var != null) {
                                            an.r(yh0Var);
                                            qf8Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) qf8Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        qf8Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) qf8Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) qf8Var2.e).addListener(new pf8(qf8Var2, (byte) 1));
                                        ((AnimatorSet) qf8Var2.e).start();
                                        ((vf8) qf8Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            vf8 vf8Var4 = vf8Var;
                            if (intValue != 11) {
                                Drawable drawable = vf8Var4.a;
                                if (drawable instanceof zu7) {
                                    zu7 zu7Var = (zu7) drawable;
                                    zu7Var.A = null;
                                    zu7Var.A();
                                    float f = zu7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            zu7Var.z();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        zu7Var.y(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            vf8Var4.a(zu7Var);
                                        } else {
                                            LinkedList linkedList6 = linkedList2;
                                            linkedList6.offer(new y47(vf8Var4, z3, zu7Var, (byte) 7));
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
                                            Collections.sort(arrayList5, new sv7((byte) 5));
                                            int size2 = arrayList5.size();
                                            for (int i11 = z; i11 < size2; i11++) {
                                                linkedList7.remove(((Integer) arrayList5.get(i11)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) qf8Var2.d).length() == 4) {
                                vf8Var4.n(z);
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
        frameLayout.addView(imageView3, tzg.d(60, 60.0f, 83, 10.0f, 0.0f, 0.0f, 4.0f));
        imageView3.setContentDescription(qo6.M0(2131754877, null));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final vf8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                LinkedList linkedList;
                vf8 vf8Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                int i4;
                boolean z3;
                boolean z4;
                byte b = r2;
                vf8 vf8Var2 = this.b;
                switch (b) {
                    case 0:
                        vf8Var2.n(false);
                        return;
                    case 1:
                        vf8Var2.b();
                        return;
                    default:
                        LinkedList linkedList4 = vf8Var2.c0;
                        LinkedList linkedList5 = vf8Var2.b0;
                        qf8 qf8Var2 = vf8Var2.s;
                        if (vf8Var2.j0 && !vf8Var2.T) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            int i5 = 4;
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qf8Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qf8Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qf8Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qf8Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qf8Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qf8Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qf8Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qf8Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qf8Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qf8Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    vf8Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) qf8Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    ArrayList arrayList2 = (ArrayList) qf8Var2.b;
                                    z = false;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) qf8Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        vf8Var = vf8Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            qf8Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            mk4.g(e, true);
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
                                            vf8 vf8Var3 = vf8Var2;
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
                                                fArr5[0] = qf8Var2.c(i7);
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
                                                fArr10[0] = qf8Var2.c(i7);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr10));
                                            } else {
                                                i4 = i7;
                                            }
                                            i7 = i4 + 1;
                                            linkedList5 = linkedList3;
                                            vf8Var2 = vf8Var3;
                                            i5 = 4;
                                            i6 = 1;
                                        }
                                        vf8Var = vf8Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i8 = 0; i8 < length; i8++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), property5, qf8Var2.c(i8)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), property5, qf8Var2.c(i8)));
                                        }
                                        yh0 yh0Var = (yh0) qf8Var2.f;
                                        if (yh0Var != null) {
                                            an.r(yh0Var);
                                            qf8Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) qf8Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        qf8Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) qf8Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) qf8Var2.e).addListener(new pf8(qf8Var2, (byte) 1));
                                        ((AnimatorSet) qf8Var2.e).start();
                                        ((vf8) qf8Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    vf8Var = vf8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            vf8 vf8Var4 = vf8Var;
                            if (intValue != 11) {
                                Drawable drawable = vf8Var4.a;
                                if (drawable instanceof zu7) {
                                    zu7 zu7Var = (zu7) drawable;
                                    zu7Var.A = null;
                                    zu7Var.A();
                                    float f = zu7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            zu7Var.z();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        zu7Var.y(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            vf8Var4.a(zu7Var);
                                        } else {
                                            LinkedList linkedList6 = linkedList2;
                                            linkedList6.offer(new y47(vf8Var4, z3, zu7Var, (byte) 7));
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
                                            Collections.sort(arrayList5, new sv7((byte) 5));
                                            int size2 = arrayList5.size();
                                            for (int i11 = z; i11 < size2; i11++) {
                                                linkedList7.remove(((Integer) arrayList5.get(i11)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) qf8Var2.d).length() == 4) {
                                vf8Var4.n(z);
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
        frameLayout.addView(view, tzg.a(-1.0f, 1.0f / an.p, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        pgaVar.addView(frameLayout2, tzg.e(-1, -1, 51));
        b6 b6Var = new b6(context, (byte) 23);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout2.addView(b6Var, tzg.e(-2, -2, 17));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b = frameLayout3;
        b6Var.addView(frameLayout3, tzg.e(-2, -2, 49));
        TextView k = de9.k(context, 1, 15.0f);
        k.setTypeface(an.o());
        k.setTextColor(-1);
        k.setText(M0);
        TextView m2 = g19.m(frameLayout3, k, tzg.d(-2, -2.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f), context);
        this.c = m2;
        m2.setTextSize(1, 14.0f);
        m2.setTextColor(-1);
        m2.setText((CharSequence) null);
        frameLayout3.addView(m2, tzg.d(-2, -2.0f, 49, 0.0f, 23.0f, 0.0f, 0.0f));
        this.f = new ArrayList(10);
        while (true) {
            if (i2 >= 12) {
                break;
            }
            sf8 sf8Var = new sf8(context);
            m6h.b(sf8Var, 0.15f, 1.5f);
            sf8Var.setTag(Integer.valueOf(i2));
            int[] iArr = m0;
            if (i2 == 11) {
                sf8Var.setBackground(f(sf8Var));
                int M = an.M(30.0f);
                sf8Var.setForeground(ord.h0(M, M, M, M, 0, 654311423, 654311423));
                sf8Var.setImage(2131231107);
                sf8Var.setOnLongClickListener(new yu(this, (byte) 8));
                sf8Var.setContentDescription(qo6.M0(2131754916, null));
                sf8Var.setNextFocusForwardId(2131296594);
                sf8Var.setAccessibilityTraversalBefore(2131296594);
            } else if (i2 == 10) {
                this.n = sf8Var;
                sf8Var.setBackground(f(sf8Var));
                int M2 = an.M(30.0f);
                sf8Var.setForeground(ord.h0(M2, M2, M2, M2, 0, 654311423, 654311423));
                sf8Var.setContentDescription(qo6.M0(2131754877, null));
                sf8Var.setImage(2131231198);
                sf8Var.setNextFocusForwardId(2131296595);
                sf8Var.setAccessibilityTraversalBefore(2131296595);
            } else {
                sf8Var.setBackground(f(sf8Var));
                int M3 = an.M(30.0f);
                sf8Var.setForeground(ord.h0(M3, M3, M3, M3, 0, 654311423, 654311423));
                sf8Var.setContentDescription(i2 + "");
                sf8Var.setNum(i2);
                if (i2 == 0) {
                    sf8Var.setNextFocusForwardId(2131296604);
                    sf8Var.setAccessibilityTraversalBefore(2131296604);
                } else if (i2 == 9) {
                    if (g()) {
                        sf8Var.setNextFocusForwardId(2131296606);
                        sf8Var.setAccessibilityTraversalBefore(2131296606);
                    } else {
                        sf8Var.setNextFocusForwardId(2131296594);
                        sf8Var.setAccessibilityTraversalBefore(2131296594);
                    }
                } else {
                    int i3 = iArr[i2 + 1];
                    sf8Var.setNextFocusForwardId(i3);
                    sf8Var.setAccessibilityTraversalBefore(i3);
                }
            }
            sf8Var.setId(iArr[i2]);
            sf8Var.setOnClickListener(new View.OnClickListener(this) {
                public final vf8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    LinkedList linkedList;
                    vf8 vf8Var;
                    LinkedList linkedList2;
                    boolean z;
                    boolean z2;
                    LinkedList linkedList3;
                    int i32;
                    int i4;
                    boolean z3;
                    boolean z4;
                    byte b = r2;
                    vf8 vf8Var2 = this.b;
                    switch (b) {
                        case 0:
                            vf8Var2.n(false);
                            return;
                        case 1:
                            vf8Var2.b();
                            return;
                        default:
                            LinkedList linkedList4 = vf8Var2.c0;
                            LinkedList linkedList5 = vf8Var2.b0;
                            qf8 qf8Var2 = vf8Var2.s;
                            if (vf8Var2.j0 && !vf8Var2.T) {
                                int intValue = ((Integer) view2.getTag()).intValue();
                                int i5 = 4;
                                switch (intValue) {
                                    case 0:
                                        linkedList = linkedList4;
                                        vf8Var = vf8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        qf8Var2.a("0");
                                        z2 = z;
                                        break;
                                    case 1:
                                        linkedList = linkedList4;
                                        vf8Var = vf8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        qf8Var2.a("1");
                                        z2 = z;
                                        break;
                                    case 2:
                                        linkedList = linkedList4;
                                        vf8Var = vf8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        qf8Var2.a("2");
                                        z2 = z;
                                        break;
                                    case 3:
                                        linkedList = linkedList4;
                                        vf8Var = vf8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        qf8Var2.a("3");
                                        z2 = z;
                                        break;
                                    case 4:
                                        linkedList = linkedList4;
                                        vf8Var = vf8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        qf8Var2.a("4");
                                        z2 = z;
                                        break;
                                    case 5:
                                        linkedList = linkedList4;
                                        vf8Var = vf8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        qf8Var2.a("5");
                                        z2 = z;
                                        break;
                                    case 6:
                                        linkedList = linkedList4;
                                        vf8Var = vf8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        qf8Var2.a("6");
                                        z2 = z;
                                        break;
                                    case 7:
                                        linkedList = linkedList4;
                                        vf8Var = vf8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        qf8Var2.a("7");
                                        z2 = z;
                                        break;
                                    case 8:
                                        linkedList = linkedList4;
                                        vf8Var = vf8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        qf8Var2.a("8");
                                        z2 = z;
                                        break;
                                    case 9:
                                        linkedList = linkedList4;
                                        vf8Var = vf8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        qf8Var2.a("9");
                                        z2 = z;
                                        break;
                                    case 10:
                                        linkedList = linkedList4;
                                        vf8Var = vf8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        vf8Var.b();
                                        z2 = z;
                                        break;
                                    case 11:
                                        ArrayList arrayList = (ArrayList) qf8Var2.c;
                                        Property property = View.TRANSLATION_Y;
                                        Property property2 = View.ALPHA;
                                        Property property3 = View.SCALE_Y;
                                        Property property4 = View.SCALE_X;
                                        ArrayList arrayList2 = (ArrayList) qf8Var2.b;
                                        z = false;
                                        Property property5 = View.TRANSLATION_X;
                                        StringBuilder sb = (StringBuilder) qf8Var2.d;
                                        if (sb.length() == 0) {
                                            linkedList = linkedList4;
                                            vf8Var = vf8Var2;
                                            linkedList2 = linkedList5;
                                            z2 = z;
                                            break;
                                        } else {
                                            try {
                                                qf8Var2.performHapticFeedback(3);
                                            } catch (Exception e) {
                                                mk4.g(e, true);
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
                                                vf8 vf8Var3 = vf8Var2;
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
                                                    fArr5[0] = qf8Var2.c(i7);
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
                                                    fArr10[0] = qf8Var2.c(i7);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr10));
                                                } else {
                                                    i4 = i7;
                                                }
                                                i7 = i4 + 1;
                                                linkedList5 = linkedList3;
                                                vf8Var2 = vf8Var3;
                                                i5 = 4;
                                                i6 = 1;
                                            }
                                            vf8Var = vf8Var2;
                                            linkedList2 = linkedList5;
                                            if (length == 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            for (int i8 = 0; i8 < length; i8++) {
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), property5, qf8Var2.c(i8)));
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), property5, qf8Var2.c(i8)));
                                            }
                                            yh0 yh0Var = (yh0) qf8Var2.f;
                                            if (yh0Var != null) {
                                                an.r(yh0Var);
                                                qf8Var2.f = null;
                                            }
                                            AnimatorSet animatorSet = (AnimatorSet) qf8Var2.e;
                                            if (animatorSet != null) {
                                                animatorSet.cancel();
                                            }
                                            AnimatorSet animatorSet2 = new AnimatorSet();
                                            qf8Var2.e = animatorSet2;
                                            animatorSet2.setDuration(150L);
                                            ((AnimatorSet) qf8Var2.e).playTogether(arrayList3);
                                            ((AnimatorSet) qf8Var2.e).addListener(new pf8(qf8Var2, (byte) 1));
                                            ((AnimatorSet) qf8Var2.e).start();
                                            ((vf8) qf8Var2.h).e();
                                            z2 = true;
                                            break;
                                        }
                                    default:
                                        linkedList = linkedList4;
                                        vf8Var = vf8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        z2 = z;
                                        break;
                                }
                                vf8 vf8Var4 = vf8Var;
                                if (intValue != 11) {
                                    Drawable drawable = vf8Var4.a;
                                    if (drawable instanceof zu7) {
                                        zu7 zu7Var = (zu7) drawable;
                                        zu7Var.A = null;
                                        zu7Var.A();
                                        float f = zu7Var.f;
                                        if (intValue == 10) {
                                            if (z2) {
                                                zu7Var.z();
                                                z4 = true;
                                            } else {
                                                z4 = z;
                                            }
                                            z3 = z;
                                        } else {
                                            z3 = true;
                                            zu7Var.y(true);
                                            z4 = true;
                                        }
                                        if (z4) {
                                            if (f >= 1.0f) {
                                                vf8Var4.a(zu7Var);
                                            } else {
                                                LinkedList linkedList6 = linkedList2;
                                                linkedList6.offer(new y47(vf8Var4, z3, zu7Var, (byte) 7));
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
                                                Collections.sort(arrayList5, new sv7((byte) 5));
                                                int size2 = arrayList5.size();
                                                for (int i11 = z; i11 < size2; i11++) {
                                                    linkedList7.remove(((Integer) arrayList5.get(i11)).intValue());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (((StringBuilder) qf8Var2.d).length() == 4) {
                                    vf8Var4.n(z);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            });
            this.f.add(sf8Var);
            i2++;
        }
        for (i = 11; i >= 0; i--) {
            this.e.addView((FrameLayout) this.f.get(i), tzg.e(60, 60, 51));
        }
        c();
    }

    public final void a(zu7 zu7Var) {
        z8b z8bVar = this.a0;
        if (z8bVar != null && z8bVar.f) {
            z8bVar.d();
        }
        mt4 mt4Var = new mt4(0.0f);
        zu7Var.A = new ha8(mt4Var, (byte) 5);
        zu7Var.A();
        z8b z8bVar2 = new z8b(mt4Var);
        z8bVar2.m = xr1.k(100.0f, 300.0f, 1.0f);
        this.a0 = z8bVar2;
        z8bVar2.a(new s41(this, zu7Var, (byte) 4));
        this.a0.b(new y30(zu7Var, (byte) 9));
        this.a0.h();
    }

    public final void b() {
        Activity X;
        xf8 xf8Var;
        if (!this.T && (X = an.X(getContext())) != null && this.n.getVisibility() == 0 && !a.x) {
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                ArrayList arrayList = launchActivity.D0;
                if (arrayList.isEmpty() && (xf8Var = launchActivity.C0) != null) {
                    if (this != xf8Var.b) {
                        return;
                    }
                } else if (w50.g(1, arrayList) != this) {
                    return;
                }
            }
            try {
                if (new xl0(new wl0(getContext(), (byte) 0)).a(15) == 0 && dug.d() && !dug.a()) {
                    g4a g4aVar = new g4a(LaunchActivity.N1, te.k(getContext()), new mr0(this, (byte) 1));
                    am0 am0Var = new am0();
                    am0Var.a = qo6.M0(2131743299, null);
                    am0Var.c = qo6.M0(2131743241, null);
                    am0Var.d = (byte) 15;
                    g4aVar.u(am0Var.a(), null);
                    o(false);
                }
            } catch (Exception e) {
                mk4.g(e, true);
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
        sf8 sf8Var = this.n;
        sf8Var.setVisibility(i);
        if (pxa.p == 1) {
            this.I.setVisibility(sf8Var.getVisibility());
        }
        if (pxa.p == 1) {
            i2 = 2131751039;
        } else if (g) {
            i2 = 2131751040;
        } else {
            i2 = 2131751041;
        }
        this.c.setText(qo6.M0(i2, null));
    }

    public final void d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > pxa.s) {
            long j = pxa.r - (elapsedRealtime - pxa.s);
            pxa.r = j;
            if (j < 0) {
                pxa.r = 0L;
            }
        }
        pxa.s = elapsedRealtime;
        pxa.z();
        long j2 = pxa.r;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        EditTextBoldCursor editTextBoldCursor = this.r;
        FrameLayout frameLayout = this.h;
        ak7 ak7Var = this.g0;
        TextView textView = this.y;
        if (i > 0) {
            int max = Math.max(1, (int) Math.ceil(j2 / 1000.0d));
            if (max != this.h0) {
                textView.setText(qo6.a0(null, null, 2131743484, qo6.G(max, "Seconds", new Object[0])));
                this.h0 = max;
            }
            if (textView.getVisibility() != 0) {
                textView.setVisibility(0);
                frameLayout.setVisibility(4);
                o(false);
                an.x1(editTextBoldCursor);
            }
            an.r(ak7Var);
            an.i3(ak7Var, 100L);
            return;
        }
        an.r(ak7Var);
        if (textView.getVisibility() == 0) {
            textView.setVisibility(4);
            frameLayout.setVisibility(0);
            o(true);
            if (pxa.p == 1) {
                an.J3(editTextBoldCursor);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.S1) {
            c();
            if (((Boolean) objArr[0]).booleanValue() && pxa.v) {
                b();
            }
        } else if (i == e38.q0 && objArr[0] != this) {
            setVisibility(8);
            j();
        }
    }

    public final void e() {
        boolean z;
        float f;
        float f2;
        qf8 qf8Var = this.s;
        if (qf8Var != null && ((StringBuilder) qf8Var.d).length() <= 0) {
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
            g19.u(scaleX.scaleY(f3), d93.h, 320L);
        }
    }

    public final uf8 f(sf8 sf8Var) {
        jo0 jo0Var = new jo0(null);
        jo0Var.e = new lf8((byte) 0);
        if (Build.VERSION.SDK_INT < 29) {
            jo0Var.f(1308622847, 1308622847);
            jo0Var.e(452984831, 452984831);
            float O = an.O(1.0f);
            float O2 = an.O(0.6666667f);
            jo0Var.f = O;
            jo0Var.h = O2;
        }
        eo0 c = this.M.c(sf8Var, jo0Var, true);
        c.s(an.M(30.0f));
        return new uf8(c);
    }

    public final boolean g() {
        if (an.X(getContext()) != null && pxa.B) {
            try {
                Context context = a.b;
                if (tq4.b(context) && tq4.a(context) && dug.d()) {
                    if (!dug.a()) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                mk4.g(th, true);
            }
        }
        return false;
    }

    public final boolean i() {
        ka6 ka6Var = this.i0;
        if (ka6Var != null && ka6Var.c()) {
            an.x1(this.r);
            return false;
        }
        return true;
    }

    public final void k() {
        an.r(this.g0);
    }

    public final void l() {
        if (!this.T) {
            d();
            if (this.y.getVisibility() != 0) {
                if (pxa.p == 1) {
                    EditTextBoldCursor editTextBoldCursor = this.r;
                    if (editTextBoldCursor != null) {
                        editTextBoldCursor.requestFocus();
                        an.J3(editTextBoldCursor);
                    }
                    an.i3(new if8(this, (byte) 0), 200L);
                }
                b();
            }
        }
    }

    public final void m(boolean z, int i, int i2, hc6 hc6Var) {
        View currentFocus;
        boolean z2;
        pg0 pg0Var;
        int i3;
        int i4;
        if (getVisibility() != 0) {
            this.T = false;
        }
        c();
        d();
        Activity X = an.X(getContext());
        int i5 = pxa.p;
        TextView textView = this.y;
        EditTextBoldCursor editTextBoldCursor = this.r;
        if (i5 == 1) {
            if (!z && textView.getVisibility() != 0 && editTextBoldCursor != null) {
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
            }
        } else if (X != null && (currentFocus = X.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
            an.x1(X.getCurrentFocus());
        }
        if (getVisibility() == 0) {
            return;
        }
        setTranslationY(0.0f);
        this.a = null;
        boolean z3 = ord.q0() instanceof zu7;
        pga pgaVar = this.w;
        if (z3) {
            z2 = !ord.I.o();
            this.a = ord.q0();
            pgaVar.setBackgroundColor(-1090519040);
        } else {
            if (ord.V && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(ord.I0()) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(ord.I0())) {
                jrd jrdVar = ord.I.m0;
                if (jrdVar != null && (i3 = jrdVar.d) != 0 && (i4 = jrdVar.e) != 0) {
                    pg0Var = new pg0(pg0.c(jrdVar.h), new int[]{i3, i4});
                } else {
                    pg0Var = null;
                }
                this.a = pg0Var;
                if (pg0Var == null) {
                    this.a = ord.q0();
                }
                if (this.a instanceof pg0) {
                    pgaVar.setBackgroundColor(570425344);
                } else {
                    pgaVar.setBackgroundColor(-1090519040);
                }
            } else {
                if (!"d".equals(ord.I0())) {
                    String I0 = ord.I0();
                    if (!ord.g0 && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(I0) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(I0)) {
                        Drawable q0 = ord.q0();
                        this.a = q0;
                        if (q0 instanceof pg0) {
                            pgaVar.setBackgroundColor(570425344);
                        } else if (q0 != null) {
                            pgaVar.setBackgroundColor(-1090519040);
                        } else {
                            pgaVar.setBackgroundColor(-11436898);
                        }
                    }
                }
                pgaVar.setBackgroundColor(-11436898);
            }
            z2 = false;
        }
        Drawable drawable = this.a;
        if (drawable instanceof zu7) {
            zu7 zu7Var = (zu7) drawable;
            int[] iArr = zu7Var.a;
            if (z2) {
                int[] iArr2 = new int[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    iArr2[i6] = ord.a(0.14f, 0.0f, iArr[i6]);
                }
                iArr = iArr2;
            }
            this.a = new zu7(false, iArr[0], iArr[1], iArr[2], iArr[3]);
            if (zu7Var.t != null && zu7Var.s < 0) {
                pgaVar.setBackgroundColor(2130706432);
            } else {
                pgaVar.setBackgroundColor(570425344);
            }
            ((zu7) this.a).t(pgaVar);
        }
        this.x.setText(qo6.M0(2131754185, null));
        int i7 = pxa.p;
        ImageView imageView = this.I;
        ImageView imageView2 = this.H;
        b6 b6Var = this.e;
        qf8 qf8Var = this.s;
        if (i7 == 0) {
            if (textView.getVisibility() != 0) {
                b6Var.setVisibility(0);
            }
            editTextBoldCursor.setVisibility(8);
            qf8Var.setVisibility(0);
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
        } else if (i7 == 1) {
            editTextBoldCursor.setFilters(new InputFilter[0]);
            editTextBoldCursor.setInputType(129);
            b6Var.setVisibility(8);
            editTextBoldCursor.setFocusable(true);
            editTextBoldCursor.setFocusableInTouchMode(true);
            editTextBoldCursor.setVisibility(0);
            qf8Var.setVisibility(8);
            imageView2.setVisibility(0);
            imageView.setVisibility(this.n.getVisibility());
        }
        setVisibility(0);
        editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor.setText("");
        qf8Var.b(false);
        if (z) {
            setAlpha(0.0f);
            getViewTreeObserver().addOnGlobalLayoutListener(new of8(this, i, i2, hc6Var));
            requestLayout();
        } else {
            setAlpha(1.0f);
            this.e0 = 1.0f;
            h(1.0f);
            tj9 tj9Var = this.Q;
            tj9Var.setScaleX(1.0f);
            tj9Var.setScaleY(1.0f);
            tj9Var.i();
            tj9Var.getAnimatedDrawable().J(38, false, false);
            if (hc6Var != null) {
                hc6Var.run();
            }
        }
        setOnTouchListener(new q72((byte) 11));
    }

    public final void n(boolean z) {
        String str;
        if (!this.T && getVisibility() == 0) {
            EditTextBoldCursor editTextBoldCursor = this.r;
            if (!z) {
                if (pxa.r <= 0) {
                    int i = pxa.p;
                    qf8 qf8Var = this.s;
                    if (i == 0) {
                        str = ((StringBuilder) qf8Var.d).toString();
                    } else if (i != 1) {
                        str = "";
                    } else {
                        str = editTextBoldCursor.getText().toString();
                    }
                    int length = str.length();
                    FrameLayout frameLayout = this.b;
                    oz0 oz0Var = oz0.NOTIFICATION_ERROR;
                    if (length == 0) {
                        oz0Var.a();
                        int i2 = -this.f0;
                        this.f0 = i2;
                        an.F3(i2, frameLayout, null);
                        return;
                    } else if (!pxa.g(str)) {
                        pxa.r();
                        if (pxa.r > 0) {
                            d();
                        }
                        editTextBoldCursor.setText("");
                        qf8Var.b(true);
                        oz0Var.a();
                        int i3 = -this.f0;
                        this.f0 = i3;
                        an.F3(i3, frameLayout, null);
                        Drawable drawable = this.a;
                        if (drawable instanceof zu7) {
                            zu7 zu7Var = (zu7) drawable;
                            LinkedList linkedList = this.b0;
                            linkedList.clear();
                            LinkedList linkedList2 = this.c0;
                            linkedList2.clear();
                            z8b z8bVar = this.a0;
                            if (z8bVar != null && z8bVar.f) {
                                linkedList.offer(new xu7(zu7Var, (byte) 2));
                                linkedList2.offer(Boolean.FALSE);
                                return;
                            }
                            zu7Var.p(true);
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
            pxa.t = 0;
            editTextBoldCursor.clearFocus();
            an.x1(editTextBoldCursor);
            if (dug.d() && dug.a()) {
                try {
                    dug.c().deleteEntry("tmessages_passcode");
                } catch (KeyStoreException e) {
                    mk4.g(e, true);
                }
                dug.c = null;
                dug.b(false);
            }
            pxa.v = false;
            pxa.z();
            e38.e().k(e38.p0, new Object[0]);
            setOnTouchListener(null);
            tf8 tf8Var = this.S;
            if (tf8Var != null) {
                tf8Var.b(this);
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
            tj9 tj9Var = this.Q;
            tj9Var.getAnimatedDrawable().L(71);
            tj9Var.getAnimatedDrawable().J(37, false, false);
            tj9Var.d();
            an.h3(new if8(this, (byte) 1));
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
        ofFloat.addUpdateListener(new jf8(this, (byte) 1));
        this.k0.addListener(new pp4((byte) 18, this, z));
        this.k0.setInterpolator(d93.h);
        this.k0.setDuration(320L);
        this.k0.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.e().b(this, e38.S1);
        e38.e().b(this, e38.q0);
        if (this.i0 == null && (getParent() instanceof View)) {
            this.i0 = new ka6((View) getParent(), false, new gi7(this, (byte) 10));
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
        e38.e().n(this, e38.S1);
        e38.e().n(this, e38.q0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        View rootView = getRootView();
        int height = (rootView.getHeight() - an.m) - an.s1(rootView);
        Rect rect = this.R;
        getWindowVisibleDisplayFrame(rect);
        this.K = height - (rect.bottom - rect.top);
        if (pxa.p == 1 && (an.S1() || getContext().getResources().getConfiguration().orientation != 2)) {
            FrameLayout frameLayout = this.h;
            if (frameLayout.getTag() != null) {
                i5 = ((Integer) frameLayout.getTag()).intValue();
            } else {
                i5 = 0;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams.topMargin = ((i5 + layoutParams.height) - (this.K / 2)) - an.m;
            frameLayout.setLayoutParams(layoutParams);
        }
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.x;
        int[] iArr = this.l0;
        textView.getLocationInWindow(iArr);
        boolean S1 = an.S1();
        tj9 tj9Var = this.Q;
        if (!S1 && getContext().getResources().getConfiguration().orientation == 2) {
            int M = iArr[1] - an.M(100.0f);
            this.P = M;
            tj9Var.setTranslationY(M);
            return;
        }
        int M2 = iArr[1] - an.M(100.0f);
        this.P = M2;
        tj9Var.setTranslationY(M2);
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
        int i8 = an.q.y;
        int M = an.M(28.0f);
        int M2 = an.M(16.0f);
        int M3 = an.M(60.0f);
        if (!an.S1() && getContext().getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        View view = this.J;
        if (view != null) {
            if (pxa.p == 1) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            view.setVisibility(i7);
        }
        b6 b6Var = this.e;
        FrameLayout frameLayout = this.d;
        FrameLayout frameLayout2 = this.h;
        tj9 tj9Var = this.Q;
        if (z) {
            if (pxa.p == 0) {
                f3 = 29.0f;
                f4 = size / 2.0f;
            } else {
                f3 = 29.0f;
                f4 = size;
            }
            tj9Var.setTranslationX((f4 / 2.0f) - an.M(f3));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            if (pxa.p == 0) {
                i5 = size / 2;
            } else {
                i5 = size;
            }
            layoutParams.width = i5;
            layoutParams.height = an.M(180.0f);
            int E = g19.E(140.0f, i8, 2);
            if (pxa.p == 0) {
                i6 = an.M(40.0f);
            } else {
                i6 = 0;
            }
            layoutParams.topMargin = E + i6;
            frameLayout2.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams2.height = i8;
            int i9 = size / 2;
            layoutParams2.leftMargin = i9;
            layoutParams2.topMargin = an.m;
            layoutParams2.width = i9;
            frameLayout.setLayoutParams(layoutParams2);
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams3.height = (M2 * 3) + an.M(82.0f) + (M3 << 2);
            layoutParams3.width = (M3 * 3) + (M << 1);
            layoutParams3.gravity = 17;
            b6Var.setLayoutParams(layoutParams3);
            f = 82.0f;
        } else {
            tj9Var.setTranslationX((size / 2.0f) - an.M(29.0f));
            int i10 = an.m;
            if (an.S1()) {
                if (size > an.M(498.0f)) {
                    i3 = g19.E(498.0f, size, 2);
                    size = an.M(498.0f);
                } else {
                    i3 = 0;
                }
                f = 82.0f;
                if (i8 > an.M(528.0f)) {
                    i10 = g19.E(528.0f, i8, 2);
                    i8 = an.M(528.0f);
                }
            } else {
                f = 82.0f;
                i3 = 0;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            int i11 = i8 / 3;
            if (pxa.p == 0) {
                i4 = an.M(40.0f);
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
            layoutParams5.height = (M2 * 3) + an.M(f) + (M3 << 2);
            layoutParams5.width = (M3 * 3) + (M << 1);
            if (an.S1()) {
                layoutParams5.gravity = 17;
            } else {
                layoutParams5.gravity = 49;
            }
            b6Var.setLayoutParams(layoutParams5);
            int i13 = i8 - layoutParams5.height;
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams6.leftMargin = i3;
            if (an.S1()) {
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
        int M4 = an.M(f2);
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

    public void setDelegate(tf8 tf8Var) {
        this.S = tf8Var;
    }

    public void j() {
    }

    public void h(float f) {
    }
}
