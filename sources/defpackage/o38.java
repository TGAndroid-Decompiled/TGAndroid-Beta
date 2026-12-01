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
public class o38 extends FrameLayout implements kr7 {
    public static final int[] j0 = {2131296594, 2131296595, 2131296596, 2131296597, 2131296598, 2131296599, 2131296600, 2131296601, 2131296602, 2131296603, 2131296604, 2131296606};
    public final ImageView E;
    public final ImageView F;
    public final View G;
    public int H;
    public final c25 I;
    public final wl0 J;
    public Bitmap K;
    public Canvas L;
    public int M;
    public final w69 N;
    public final Rect O;
    public m38 P;
    public boolean Q;
    public AnimatorSet R;
    public AnimatorSet S;
    public ValueAnimator T;
    public uua U;
    public final LinkedList V;
    public final LinkedList W;
    public Drawable a;
    public final ArrayList a0;
    public final FrameLayout b;
    public float b0;
    public final TextView c;
    public int c0;
    public final FrameLayout d;
    public final f87 d0;
    public final b6 e;
    public int e0;
    public final ArrayList f;
    public s06 f0;
    public boolean g0;
    public final FrameLayout h;
    public ValueAnimator h0;
    public final int[] i0;
    public final l38 n;
    public final EditTextBoldCursor r;
    public final j38 s;
    public final rt w;
    public final TextView x;
    public final TextView y;

    public o38(Context context) {
        super(context);
        int i;
        String M0 = ue6.M0(2131743495, null);
        int i2 = 0;
        this.H = 0;
        c25 c25Var = new c25();
        this.I = c25Var;
        wl0 wl0Var = new wl0(c25Var, c25Var, c25Var);
        this.J = wl0Var;
        ld9 ld9Var = new ld9(0, false);
        this.O = new Rect();
        this.V = new LinkedList();
        this.W = new LinkedList();
        this.a0 = new ArrayList();
        this.c0 = -12;
        this.d0 = new f87(this, (byte) 7);
        this.g0 = true;
        this.i0 = new int[2];
        setWillNotDraw(false);
        setVisibility(8);
        rt rtVar = new rt(this, context);
        this.w = rtVar;
        rtVar.setWillNotDraw(false);
        addView(rtVar, vxe.c(-1.0f, -1));
        wl0Var.h = new eoc(rtVar);
        wl0Var.i = rtVar;
        wl0Var.g = ld9Var;
        ?? imageView = new ImageView(context);
        this.N = imageView;
        imageView.f(2131624114, 58, 58, null);
        imageView.setAutoRepeat(false);
        addView((View) imageView, vxe.e(58, 58, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        rtVar.addView(frameLayout, vxe.c(-1.0f, -1));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 18.33f);
        textView.setGravity(1);
        textView.setTypeface(gl.o());
        textView.setAlpha(0.0f);
        TextView l = zo8.l(frameLayout, textView, vxe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 128.0f), context);
        this.y = l;
        l.setTextColor(-1);
        l.setTextSize(1, 15.0f);
        l.setGravity(1);
        l.setVisibility(4);
        rtVar.addView(l, vxe.e(-2, -2, 17));
        j38 j38Var = new j38(this, context);
        this.s = j38Var;
        frameLayout.addView(j38Var, vxe.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 46.0f));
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
        editTextBoldCursor.setCursorSize(gl.M(32.0f));
        frameLayout.addView(editTextBoldCursor, vxe.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 0.0f));
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 17));
        editTextBoldCursor.addTextChangedListener(new uk6(this, (byte) 5));
        editTextBoldCursor.setCustomSelectionActionModeCallback(new a38((byte) 1));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setImageResource(2131232532);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackgroundResource(2131230884);
        frameLayout.addView(imageView2, vxe.d(60, 60.0f, 85, 0.0f, 0.0f, 10.0f, 4.0f));
        imageView2.setContentDescription(ue6.M0(2131751311, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final o38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                LinkedList linkedList;
                o38 o38Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                boolean z3;
                boolean z4;
                byte b = r2;
                o38 o38Var2 = this.b;
                switch (b) {
                    case 0:
                        o38Var2.n(false);
                        return;
                    case 1:
                        o38Var2.b();
                        return;
                    default:
                        LinkedList linkedList4 = o38Var2.W;
                        LinkedList linkedList5 = o38Var2.V;
                        j38 j38Var2 = o38Var2.s;
                        if (o38Var2.g0 && !o38Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j38Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j38Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j38Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j38Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j38Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j38Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j38Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j38Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j38Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j38Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o38Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) j38Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    z = false;
                                    ArrayList arrayList2 = (ArrayList) j38Var2.b;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) j38Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        o38Var = o38Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            j38Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            zd4.g(e, true);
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
                                            o38 o38Var3 = o38Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property4, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property3, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property2, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property5, j38Var2.c(i4)));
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
                                                fArr5[0] = j38Var2.c(i4);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr5));
                                            }
                                            i4++;
                                            linkedList5 = linkedList3;
                                            o38Var2 = o38Var3;
                                        }
                                        o38Var = o38Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i5 = 0; i5 < length; i5++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), property5, j38Var2.c(i5)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), property5, j38Var2.c(i5)));
                                        }
                                        qf0 qf0Var = (qf0) j38Var2.f;
                                        if (qf0Var != null) {
                                            gl.r(qf0Var);
                                            j38Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) j38Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        j38Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) j38Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) j38Var2.e).addListener(new i38(j38Var2, (byte) 1));
                                        ((AnimatorSet) j38Var2.e).start();
                                        ((o38) j38Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            o38 o38Var4 = o38Var;
                            if (intValue != 11) {
                                Drawable drawable = o38Var4.a;
                                if (drawable instanceof tk7) {
                                    tk7 tk7Var = (tk7) drawable;
                                    tk7Var.C = null;
                                    tk7Var.x();
                                    float f = tk7Var.h;
                                    if (intValue == 10) {
                                        if (z2) {
                                            tk7Var.w();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        tk7Var.v(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            o38Var4.a(tk7Var);
                                        } else {
                                            LinkedList linkedList6 = linkedList2;
                                            linkedList6.offer(new yu6(o38Var4, z3, tk7Var, (byte) 6));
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
                                            Collections.sort(arrayList5, new zp7((byte) 3));
                                            int size2 = arrayList5.size();
                                            for (int i8 = z; i8 < size2; i8++) {
                                                linkedList7.remove(((Integer) arrayList5.get(i8)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) j38Var2.d).length() == 4) {
                                o38Var4.n(z);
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
        frameLayout.addView(imageView3, vxe.d(60, 60.0f, 83, 10.0f, 0.0f, 0.0f, 4.0f));
        imageView3.setContentDescription(ue6.M0(2131754877, null));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final o38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                LinkedList linkedList;
                o38 o38Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                boolean z3;
                boolean z4;
                byte b = r2;
                o38 o38Var2 = this.b;
                switch (b) {
                    case 0:
                        o38Var2.n(false);
                        return;
                    case 1:
                        o38Var2.b();
                        return;
                    default:
                        LinkedList linkedList4 = o38Var2.W;
                        LinkedList linkedList5 = o38Var2.V;
                        j38 j38Var2 = o38Var2.s;
                        if (o38Var2.g0 && !o38Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j38Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j38Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j38Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j38Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j38Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j38Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j38Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j38Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j38Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j38Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o38Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) j38Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    z = false;
                                    ArrayList arrayList2 = (ArrayList) j38Var2.b;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) j38Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        o38Var = o38Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            j38Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            zd4.g(e, true);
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
                                            o38 o38Var3 = o38Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property4, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property3, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property2, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property5, j38Var2.c(i4)));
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
                                                fArr5[0] = j38Var2.c(i4);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr5));
                                            }
                                            i4++;
                                            linkedList5 = linkedList3;
                                            o38Var2 = o38Var3;
                                        }
                                        o38Var = o38Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i5 = 0; i5 < length; i5++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), property5, j38Var2.c(i5)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), property5, j38Var2.c(i5)));
                                        }
                                        qf0 qf0Var = (qf0) j38Var2.f;
                                        if (qf0Var != null) {
                                            gl.r(qf0Var);
                                            j38Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) j38Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        j38Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) j38Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) j38Var2.e).addListener(new i38(j38Var2, (byte) 1));
                                        ((AnimatorSet) j38Var2.e).start();
                                        ((o38) j38Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    o38Var = o38Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            o38 o38Var4 = o38Var;
                            if (intValue != 11) {
                                Drawable drawable = o38Var4.a;
                                if (drawable instanceof tk7) {
                                    tk7 tk7Var = (tk7) drawable;
                                    tk7Var.C = null;
                                    tk7Var.x();
                                    float f = tk7Var.h;
                                    if (intValue == 10) {
                                        if (z2) {
                                            tk7Var.w();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        tk7Var.v(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            o38Var4.a(tk7Var);
                                        } else {
                                            LinkedList linkedList6 = linkedList2;
                                            linkedList6.offer(new yu6(o38Var4, z3, tk7Var, (byte) 6));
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
                                            Collections.sort(arrayList5, new zp7((byte) 3));
                                            int size2 = arrayList5.size();
                                            for (int i8 = z; i8 < size2; i8++) {
                                                linkedList7.remove(((Integer) arrayList5.get(i8)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) j38Var2.d).length() == 4) {
                                o38Var4.n(z);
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
        frameLayout.addView(view, vxe.a(-1.0f, 1.0f / gl.p, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        rtVar.addView(frameLayout2, vxe.e(-1, -1, 51));
        b6 b6Var = new b6(context, (byte) 22);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout2.addView(b6Var, vxe.e(-2, -2, 17));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b = frameLayout3;
        b6Var.addView(frameLayout3, vxe.e(-2, -2, 49));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(gl.o());
        textView2.setTextColor(-1);
        textView2.setText(M0);
        TextView l2 = zo8.l(frameLayout3, textView2, vxe.d(-2, -2.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f), context);
        this.c = l2;
        l2.setTextSize(1, 14.0f);
        l2.setTextColor(-1);
        l2.setText((CharSequence) null);
        frameLayout3.addView(l2, vxe.d(-2, -2.0f, 49, 0.0f, 23.0f, 0.0f, 0.0f));
        this.f = new ArrayList(10);
        while (true) {
            if (i2 >= 12) {
                break;
            }
            l38 l38Var = new l38(context);
            g4f.b(l38Var, 0.15f, 1.5f);
            l38Var.setTag(Integer.valueOf(i2));
            int[] iArr = j0;
            if (i2 == 11) {
                l38Var.setBackground(f(l38Var));
                int M = gl.M(30.0f);
                l38Var.setForeground(etb.i0(M, M, M, M, 0, 654311423, 654311423));
                l38Var.setImage(2131231106);
                l38Var.setOnLongClickListener(new xs(this, (byte) 7));
                l38Var.setContentDescription(ue6.M0(2131754916, null));
                l38Var.setNextFocusForwardId(2131296594);
                l38Var.setAccessibilityTraversalBefore(2131296594);
            } else if (i2 == 10) {
                this.n = l38Var;
                l38Var.setBackground(f(l38Var));
                int M2 = gl.M(30.0f);
                l38Var.setForeground(etb.i0(M2, M2, M2, M2, 0, 654311423, 654311423));
                l38Var.setContentDescription(ue6.M0(2131754877, null));
                l38Var.setImage(2131231195);
                l38Var.setNextFocusForwardId(2131296595);
                l38Var.setAccessibilityTraversalBefore(2131296595);
            } else {
                l38Var.setBackground(f(l38Var));
                int M3 = gl.M(30.0f);
                l38Var.setForeground(etb.i0(M3, M3, M3, M3, 0, 654311423, 654311423));
                l38Var.setContentDescription(i2 + "");
                l38Var.setNum(i2);
                if (i2 == 0) {
                    l38Var.setNextFocusForwardId(2131296604);
                    l38Var.setAccessibilityTraversalBefore(2131296604);
                } else if (i2 == 9) {
                    if (g()) {
                        l38Var.setNextFocusForwardId(2131296606);
                        l38Var.setAccessibilityTraversalBefore(2131296606);
                    } else {
                        l38Var.setNextFocusForwardId(2131296594);
                        l38Var.setAccessibilityTraversalBefore(2131296594);
                    }
                } else {
                    int i3 = iArr[i2 + 1];
                    l38Var.setNextFocusForwardId(i3);
                    l38Var.setAccessibilityTraversalBefore(i3);
                }
            }
            l38Var.setId(iArr[i2]);
            l38Var.setOnClickListener(new View.OnClickListener(this) {
                public final o38 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    LinkedList linkedList;
                    o38 o38Var;
                    LinkedList linkedList2;
                    boolean z;
                    boolean z2;
                    LinkedList linkedList3;
                    int i32;
                    boolean z3;
                    boolean z4;
                    byte b = r2;
                    o38 o38Var2 = this.b;
                    switch (b) {
                        case 0:
                            o38Var2.n(false);
                            return;
                        case 1:
                            o38Var2.b();
                            return;
                        default:
                            LinkedList linkedList4 = o38Var2.W;
                            LinkedList linkedList5 = o38Var2.V;
                            j38 j38Var2 = o38Var2.s;
                            if (o38Var2.g0 && !o38Var2.Q) {
                                int intValue = ((Integer) view2.getTag()).intValue();
                                switch (intValue) {
                                    case 0:
                                        linkedList = linkedList4;
                                        o38Var = o38Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j38Var2.a("0");
                                        z2 = z;
                                        break;
                                    case 1:
                                        linkedList = linkedList4;
                                        o38Var = o38Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j38Var2.a("1");
                                        z2 = z;
                                        break;
                                    case 2:
                                        linkedList = linkedList4;
                                        o38Var = o38Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j38Var2.a("2");
                                        z2 = z;
                                        break;
                                    case 3:
                                        linkedList = linkedList4;
                                        o38Var = o38Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j38Var2.a("3");
                                        z2 = z;
                                        break;
                                    case 4:
                                        linkedList = linkedList4;
                                        o38Var = o38Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j38Var2.a("4");
                                        z2 = z;
                                        break;
                                    case 5:
                                        linkedList = linkedList4;
                                        o38Var = o38Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j38Var2.a("5");
                                        z2 = z;
                                        break;
                                    case 6:
                                        linkedList = linkedList4;
                                        o38Var = o38Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j38Var2.a("6");
                                        z2 = z;
                                        break;
                                    case 7:
                                        linkedList = linkedList4;
                                        o38Var = o38Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j38Var2.a("7");
                                        z2 = z;
                                        break;
                                    case 8:
                                        linkedList = linkedList4;
                                        o38Var = o38Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j38Var2.a("8");
                                        z2 = z;
                                        break;
                                    case 9:
                                        linkedList = linkedList4;
                                        o38Var = o38Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j38Var2.a("9");
                                        z2 = z;
                                        break;
                                    case 10:
                                        linkedList = linkedList4;
                                        o38Var = o38Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        o38Var.b();
                                        z2 = z;
                                        break;
                                    case 11:
                                        ArrayList arrayList = (ArrayList) j38Var2.c;
                                        Property property = View.TRANSLATION_Y;
                                        Property property2 = View.ALPHA;
                                        Property property3 = View.SCALE_Y;
                                        Property property4 = View.SCALE_X;
                                        z = false;
                                        ArrayList arrayList2 = (ArrayList) j38Var2.b;
                                        Property property5 = View.TRANSLATION_X;
                                        StringBuilder sb = (StringBuilder) j38Var2.d;
                                        if (sb.length() == 0) {
                                            linkedList = linkedList4;
                                            o38Var = o38Var2;
                                            linkedList2 = linkedList5;
                                            z2 = z;
                                            break;
                                        } else {
                                            try {
                                                j38Var2.performHapticFeedback(3);
                                            } catch (Exception e) {
                                                zd4.g(e, true);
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
                                                o38 o38Var3 = o38Var2;
                                                if (textView22.getAlpha() != 0.0f) {
                                                    linkedList3 = linkedList5;
                                                    i32 = 1;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property4, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property3, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property2, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property5, j38Var2.c(i4)));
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
                                                    fArr5[0] = j38Var2.c(i4);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr5));
                                                }
                                                i4++;
                                                linkedList5 = linkedList3;
                                                o38Var2 = o38Var3;
                                            }
                                            o38Var = o38Var2;
                                            linkedList2 = linkedList5;
                                            if (length == 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            for (int i5 = 0; i5 < length; i5++) {
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), property5, j38Var2.c(i5)));
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), property5, j38Var2.c(i5)));
                                            }
                                            qf0 qf0Var = (qf0) j38Var2.f;
                                            if (qf0Var != null) {
                                                gl.r(qf0Var);
                                                j38Var2.f = null;
                                            }
                                            AnimatorSet animatorSet = (AnimatorSet) j38Var2.e;
                                            if (animatorSet != null) {
                                                animatorSet.cancel();
                                            }
                                            AnimatorSet animatorSet2 = new AnimatorSet();
                                            j38Var2.e = animatorSet2;
                                            animatorSet2.setDuration(150L);
                                            ((AnimatorSet) j38Var2.e).playTogether(arrayList3);
                                            ((AnimatorSet) j38Var2.e).addListener(new i38(j38Var2, (byte) 1));
                                            ((AnimatorSet) j38Var2.e).start();
                                            ((o38) j38Var2.h).e();
                                            z2 = true;
                                            break;
                                        }
                                    default:
                                        linkedList = linkedList4;
                                        o38Var = o38Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        z2 = z;
                                        break;
                                }
                                o38 o38Var4 = o38Var;
                                if (intValue != 11) {
                                    Drawable drawable = o38Var4.a;
                                    if (drawable instanceof tk7) {
                                        tk7 tk7Var = (tk7) drawable;
                                        tk7Var.C = null;
                                        tk7Var.x();
                                        float f = tk7Var.h;
                                        if (intValue == 10) {
                                            if (z2) {
                                                tk7Var.w();
                                                z4 = true;
                                            } else {
                                                z4 = z;
                                            }
                                            z3 = z;
                                        } else {
                                            z3 = true;
                                            tk7Var.v(true);
                                            z4 = true;
                                        }
                                        if (z4) {
                                            if (f >= 1.0f) {
                                                o38Var4.a(tk7Var);
                                            } else {
                                                LinkedList linkedList6 = linkedList2;
                                                linkedList6.offer(new yu6(o38Var4, z3, tk7Var, (byte) 6));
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
                                                Collections.sort(arrayList5, new zp7((byte) 3));
                                                int size2 = arrayList5.size();
                                                for (int i8 = z; i8 < size2; i8++) {
                                                    linkedList7.remove(((Integer) arrayList5.get(i8)).intValue());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (((StringBuilder) j38Var2.d).length() == 4) {
                                    o38Var4.n(z);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            });
            this.f.add(l38Var);
            i2++;
        }
        for (i = 11; i >= 0; i--) {
            this.e.addView((FrameLayout) this.f.get(i), vxe.e(60, 60, 51));
        }
        c();
    }

    public final void a(tk7 tk7Var) {
        uua uuaVar = this.U;
        if (uuaVar != null && uuaVar.f) {
            uuaVar.d();
        }
        vm4 vm4Var = new vm4(0.0f);
        tk7Var.C = new gp6(vm4Var, (byte) 29);
        tk7Var.x();
        uua uuaVar2 = new uua(vm4Var);
        uuaVar2.m = pp1.j(100.0f, 300.0f, 1.0f);
        this.U = uuaVar2;
        uuaVar2.a(new j21(this, tk7Var, (byte) 4));
        this.U.b(new s10(tk7Var, (byte) 9));
        this.U.h();
    }

    public final void b() {
        Activity X;
        q38 q38Var;
        if (!this.Q && (X = gl.X(getContext())) != null && this.n.getVisibility() == 0 && !a.x) {
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                ArrayList arrayList = launchActivity.A0;
                if (arrayList.isEmpty() && (q38Var = launchActivity.z0) != null) {
                    if (this != q38Var.b) {
                        return;
                    }
                } else if (m00.g(1, arrayList) != this) {
                    return;
                }
            }
            try {
                if (new qj0(new pj0(getContext())).a(15) == 0 && fre.d() && !fre.a()) {
                    sed sedVar = new sed(LaunchActivity.H1, qr.g(getContext()), new dp0(this, (byte) 1));
                    tj0 tj0Var = new tj0();
                    tj0Var.a = ue6.M0(2131743495, null);
                    tj0Var.c = ue6.M0(2131743437, null);
                    tj0Var.d = (byte) 15;
                    sedVar.E0(tj0Var.a(), null);
                    o(false);
                }
            } catch (Exception e) {
                zd4.g(e, true);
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
        l38 l38Var = this.n;
        l38Var.setVisibility(i);
        if (wja.q == 1) {
            this.F.setVisibility(l38Var.getVisibility());
        }
        if (wja.q == 1) {
            i2 = 2131751073;
        } else if (g) {
            i2 = 2131751074;
        } else {
            i2 = 2131751075;
        }
        this.c.setText(ue6.M0(i2, null));
    }

    public final void d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > wja.t) {
            long j = wja.s - (elapsedRealtime - wja.t);
            wja.s = j;
            if (j < 0) {
                wja.s = 0L;
            }
        }
        wja.t = elapsedRealtime;
        wja.x();
        long j2 = wja.s;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        EditTextBoldCursor editTextBoldCursor = this.r;
        FrameLayout frameLayout = this.h;
        f87 f87Var = this.d0;
        TextView textView = this.y;
        if (i > 0) {
            int max = Math.max(1, (int) Math.ceil(j2 / 1000.0d));
            if (max != this.e0) {
                textView.setText(ue6.a0(null, null, 2131743680, ue6.G(max, "Seconds", new Object[0])));
                this.e0 = max;
            }
            if (textView.getVisibility() != 0) {
                textView.setVisibility(0);
                frameLayout.setVisibility(4);
                o(false);
                gl.u1(editTextBoldCursor);
            }
            gl.r(f87Var);
            gl.e3(f87Var, 100L);
            return;
        }
        gl.r(f87Var);
        if (textView.getVisibility() == 0) {
            textView.setVisibility(4);
            frameLayout.setVisibility(0);
            o(true);
            if (wja.q == 1) {
                gl.F3(editTextBoldCursor);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.Q1) {
            c();
            if (((Boolean) objArr[0]).booleanValue() && wja.w) {
                b();
            }
        } else if (i == or7.o0 && objArr[0] != this) {
            setVisibility(8);
            j();
        }
    }

    public final void e() {
        boolean z;
        float f;
        float f2;
        j38 j38Var = this.s;
        if (j38Var != null && ((StringBuilder) j38Var.d).length() <= 0) {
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
            zo8.t(scaleX.scaleY(f3), q53.h, 320L);
        }
    }

    public final n38 f(l38 l38Var) {
        zl0 zl0Var = new zl0(null);
        zl0Var.e = new bt7((byte) 20);
        if (Build.VERSION.SDK_INT < 29) {
            zl0Var.f(1308622847, 1308622847);
            zl0Var.e(452984831, 452984831);
            float O = gl.O(1.0f);
            float O2 = gl.O(0.6666667f);
            zl0Var.f = O;
            zl0Var.h = O2;
        }
        ul0 c = this.J.c(l38Var, zl0Var, true);
        c.s(gl.M(30.0f));
        return new n38(c);
    }

    public final boolean g() {
        if (gl.X(getContext()) != null && wja.C) {
            try {
                Context context = a.b;
                if (dk4.b(context) && dk4.a(context) && fre.d()) {
                    if (!fre.a()) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                zd4.g(th, true);
            }
        }
        return false;
    }

    public final boolean i() {
        s06 s06Var = this.f0;
        if (s06Var != null && s06Var.c()) {
            gl.u1(this.r);
            return false;
        }
        return true;
    }

    public final void k() {
        gl.r(this.d0);
    }

    public final void l() {
        if (!this.Q) {
            d();
            if (this.y.getVisibility() != 0) {
                if (wja.q == 1) {
                    EditTextBoldCursor editTextBoldCursor = this.r;
                    if (editTextBoldCursor != null) {
                        editTextBoldCursor.requestFocus();
                        gl.F3(editTextBoldCursor);
                    }
                    gl.e3(new c38(this, (byte) 0), 200L);
                }
                b();
            }
        }
    }

    public final void m(boolean z, int i, int i2, tj5 tj5Var) {
        View currentFocus;
        boolean z2;
        ie0 ie0Var;
        int i3;
        int i4;
        if (getVisibility() != 0) {
            this.Q = false;
        }
        c();
        d();
        Activity X = gl.X(getContext());
        int i5 = wja.q;
        TextView textView = this.y;
        EditTextBoldCursor editTextBoldCursor = this.r;
        if (i5 == 1) {
            if (!z && textView.getVisibility() != 0 && editTextBoldCursor != null) {
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
            }
        } else if (X != null && (currentFocus = X.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
            gl.u1(X.getCurrentFocus());
        }
        if (getVisibility() == 0) {
            return;
        }
        setTranslationY(0.0f);
        this.a = null;
        boolean z3 = etb.r0() instanceof tk7;
        rt rtVar = this.w;
        if (z3) {
            z2 = !etb.I.o();
            this.a = etb.r0();
            rtVar.setBackgroundColor(-1090519040);
        } else {
            if (etb.V && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(etb.I0()) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(etb.I0())) {
                zsb zsbVar = etb.I.j0;
                if (zsbVar != null && (i3 = zsbVar.d) != 0 && (i4 = zsbVar.e) != 0) {
                    ie0Var = new ie0(ie0.c(zsbVar.h), new int[]{i3, i4});
                } else {
                    ie0Var = null;
                }
                this.a = ie0Var;
                if (ie0Var == null) {
                    this.a = etb.r0();
                }
                if (this.a instanceof ie0) {
                    rtVar.setBackgroundColor(570425344);
                } else {
                    rtVar.setBackgroundColor(-1090519040);
                }
            } else {
                if (!"d".equals(etb.I0())) {
                    String I0 = etb.I0();
                    if (!etb.i0 && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(I0) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(I0)) {
                        Drawable r0 = etb.r0();
                        this.a = r0;
                        if (r0 instanceof ie0) {
                            rtVar.setBackgroundColor(570425344);
                        } else if (r0 != null) {
                            rtVar.setBackgroundColor(-1090519040);
                        } else {
                            rtVar.setBackgroundColor(-11436898);
                        }
                    }
                }
                rtVar.setBackgroundColor(-11436898);
            }
            z2 = false;
        }
        Drawable drawable = this.a;
        if (drawable instanceof tk7) {
            tk7 tk7Var = (tk7) drawable;
            int[] iArr = tk7Var.a;
            if (z2) {
                int[] iArr2 = new int[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    iArr2[i6] = etb.a(0.14f, 0.0f, iArr[i6]);
                }
                iArr = iArr2;
            }
            this.a = new tk7(iArr[0], iArr[1], iArr[2], iArr[3], false, false);
            if (tk7Var.u != null && tk7Var.q < 0) {
                rtVar.setBackgroundColor(2130706432);
            } else {
                rtVar.setBackgroundColor(570425344);
            }
            ((tk7) this.a).p(rtVar);
        }
        this.x.setText(ue6.M0(2131754217, null));
        int i7 = wja.q;
        ImageView imageView = this.F;
        ImageView imageView2 = this.E;
        b6 b6Var = this.e;
        j38 j38Var = this.s;
        if (i7 == 0) {
            if (textView.getVisibility() != 0) {
                b6Var.setVisibility(0);
            }
            editTextBoldCursor.setVisibility(8);
            j38Var.setVisibility(0);
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
        } else if (i7 == 1) {
            editTextBoldCursor.setFilters(new InputFilter[0]);
            editTextBoldCursor.setInputType(129);
            b6Var.setVisibility(8);
            editTextBoldCursor.setFocusable(true);
            editTextBoldCursor.setFocusableInTouchMode(true);
            editTextBoldCursor.setVisibility(0);
            j38Var.setVisibility(8);
            imageView2.setVisibility(0);
            imageView.setVisibility(this.n.getVisibility());
        }
        setVisibility(0);
        editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor.setText("");
        j38Var.b(false);
        if (z) {
            setAlpha(0.0f);
            getViewTreeObserver().addOnGlobalLayoutListener(new h38(this, i, i2, tj5Var));
            requestLayout();
        } else {
            setAlpha(1.0f);
            this.b0 = 1.0f;
            h(1.0f);
            w69 w69Var = this.N;
            w69Var.setScaleX(1.0f);
            w69Var.setScaleY(1.0f);
            w69Var.i();
            w69Var.getAnimatedDrawable().I(38, false, false);
            if (tj5Var != null) {
                tj5Var.run();
            }
        }
        setOnTouchListener(new q02((byte) 15));
    }

    public final void n(boolean z) {
        String str;
        if (!this.Q && getVisibility() == 0) {
            EditTextBoldCursor editTextBoldCursor = this.r;
            if (!z) {
                if (wja.s <= 0) {
                    int i = wja.q;
                    j38 j38Var = this.s;
                    if (i == 0) {
                        str = ((StringBuilder) j38Var.d).toString();
                    } else if (i != 1) {
                        str = "";
                    } else {
                        str = editTextBoldCursor.getText().toString();
                    }
                    int length = str.length();
                    FrameLayout frameLayout = this.b;
                    jx0 jx0Var = jx0.NOTIFICATION_ERROR;
                    if (length == 0) {
                        jx0Var.a();
                        int i2 = -this.c0;
                        this.c0 = i2;
                        gl.B3(i2, frameLayout, null);
                        return;
                    } else if (!wja.g(str)) {
                        wja.r();
                        if (wja.s > 0) {
                            d();
                        }
                        editTextBoldCursor.setText("");
                        j38Var.b(true);
                        jx0Var.a();
                        int i3 = -this.c0;
                        this.c0 = i3;
                        gl.B3(i3, frameLayout, null);
                        Drawable drawable = this.a;
                        if (drawable instanceof tk7) {
                            tk7 tk7Var = (tk7) drawable;
                            LinkedList linkedList = this.V;
                            linkedList.clear();
                            LinkedList linkedList2 = this.W;
                            linkedList2.clear();
                            uua uuaVar = this.U;
                            if (uuaVar != null && uuaVar.f) {
                                linkedList.offer(new sk7(tk7Var, (byte) 1));
                                linkedList2.offer(Boolean.FALSE);
                                return;
                            }
                            tk7Var.m(true);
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
            wja.u = 0;
            editTextBoldCursor.clearFocus();
            gl.u1(editTextBoldCursor);
            if (fre.d() && fre.a()) {
                try {
                    fre.c().deleteEntry("tmessages_passcode");
                } catch (KeyStoreException e) {
                    zd4.g(e, true);
                }
                fre.c = null;
                fre.b(false);
            }
            wja.w = false;
            wja.x();
            or7.e().k(or7.n0, new Object[0]);
            setOnTouchListener(null);
            m38 m38Var = this.P;
            if (m38Var != null) {
                m38Var.j(this);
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
            w69 w69Var = this.N;
            w69Var.getAnimatedDrawable().K(71);
            w69Var.getAnimatedDrawable().I(37, false, false);
            w69Var.d();
            gl.d3(new c38(this, (byte) 1));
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
        ofFloat.addUpdateListener(new d38(this, (byte) 1));
        this.h0.addListener(new eh4((byte) 19, this, z));
        this.h0.setInterpolator(q53.h);
        this.h0.setDuration(320L);
        this.h0.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.e().b(this, or7.Q1);
        or7.e().b(this, or7.o0);
        if (this.f0 == null && (getParent() instanceof View)) {
            this.f0 = new s06((View) getParent(), false, new vl7(this, (byte) 9));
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
        or7.e().n(this, or7.Q1);
        or7.e().n(this, or7.o0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        View rootView = getRootView();
        int height = (rootView.getHeight() - gl.m) - gl.p1(rootView);
        Rect rect = this.O;
        getWindowVisibleDisplayFrame(rect);
        this.H = height - (rect.bottom - rect.top);
        if (wja.q == 1 && (gl.P1() || getContext().getResources().getConfiguration().orientation != 2)) {
            FrameLayout frameLayout = this.h;
            if (frameLayout.getTag() != null) {
                i5 = ((Integer) frameLayout.getTag()).intValue();
            } else {
                i5 = 0;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams.topMargin = ((i5 + layoutParams.height) - (this.H / 2)) - gl.m;
            frameLayout.setLayoutParams(layoutParams);
        }
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.x;
        int[] iArr = this.i0;
        textView.getLocationInWindow(iArr);
        boolean P1 = gl.P1();
        w69 w69Var = this.N;
        if (!P1 && getContext().getResources().getConfiguration().orientation == 2) {
            int M = iArr[1] - gl.M(100.0f);
            this.M = M;
            w69Var.setTranslationY(M);
            return;
        }
        int M2 = iArr[1] - gl.M(100.0f);
        this.M = M2;
        w69Var.setTranslationY(M2);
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
        int i8 = gl.q.y;
        int M = gl.M(28.0f);
        int M2 = gl.M(16.0f);
        int M3 = gl.M(60.0f);
        if (!gl.P1() && getContext().getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        View view = this.G;
        if (view != null) {
            if (wja.q == 1) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            view.setVisibility(i7);
        }
        b6 b6Var = this.e;
        FrameLayout frameLayout = this.d;
        FrameLayout frameLayout2 = this.h;
        w69 w69Var = this.N;
        if (z) {
            if (wja.q == 0) {
                f3 = 29.0f;
                f4 = size / 2.0f;
            } else {
                f3 = 29.0f;
                f4 = size;
            }
            w69Var.setTranslationX((f4 / 2.0f) - gl.M(f3));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            if (wja.q == 0) {
                i5 = size / 2;
            } else {
                i5 = size;
            }
            layoutParams.width = i5;
            layoutParams.height = gl.M(180.0f);
            int D = zo8.D(140.0f, i8, 2);
            if (wja.q == 0) {
                i6 = gl.M(40.0f);
            } else {
                i6 = 0;
            }
            layoutParams.topMargin = D + i6;
            frameLayout2.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams2.height = i8;
            int i9 = size / 2;
            layoutParams2.leftMargin = i9;
            layoutParams2.topMargin = gl.m;
            layoutParams2.width = i9;
            frameLayout.setLayoutParams(layoutParams2);
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams3.height = (M2 * 3) + gl.M(82.0f) + (M3 << 2);
            layoutParams3.width = (M3 * 3) + (M << 1);
            layoutParams3.gravity = 17;
            b6Var.setLayoutParams(layoutParams3);
            f = 82.0f;
        } else {
            w69Var.setTranslationX((size / 2.0f) - gl.M(29.0f));
            int i10 = gl.m;
            if (gl.P1()) {
                if (size > gl.M(498.0f)) {
                    i3 = zo8.D(498.0f, size, 2);
                    size = gl.M(498.0f);
                } else {
                    i3 = 0;
                }
                f = 82.0f;
                if (i8 > gl.M(528.0f)) {
                    i10 = zo8.D(528.0f, i8, 2);
                    i8 = gl.M(528.0f);
                }
            } else {
                f = 82.0f;
                i3 = 0;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            int i11 = i8 / 3;
            if (wja.q == 0) {
                i4 = gl.M(40.0f);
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
            layoutParams5.height = (M2 * 3) + gl.M(f) + (M3 << 2);
            layoutParams5.width = (M3 * 3) + (M << 1);
            if (gl.P1()) {
                layoutParams5.gravity = 17;
            } else {
                layoutParams5.gravity = 49;
            }
            b6Var.setLayoutParams(layoutParams5);
            int i13 = i8 - layoutParams5.height;
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams6.leftMargin = i3;
            if (gl.P1()) {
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
        int M4 = gl.M(f2);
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

    public void setDelegate(m38 m38Var) {
        this.P = m38Var;
    }

    public void j() {
    }

    public void h(float f) {
    }
}
