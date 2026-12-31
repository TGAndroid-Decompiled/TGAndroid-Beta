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
public class g58 extends FrameLayout implements ss7 {
    public static final int[] m0 = {2131296594, 2131296595, 2131296596, 2131296597, 2131296598, 2131296599, 2131296600, 2131296601, 2131296602, 2131296603, 2131296604, 2131296606};
    public final ImageView H;
    public final ImageView I;
    public final View J;
    public int K;
    public final f45 L;
    public final en0 M;
    public Bitmap N;
    public Canvas O;
    public int P;
    public final d79 Q;
    public final Rect R;
    public e58 S;
    public boolean T;
    public AnimatorSet U;
    public AnimatorSet V;
    public ValueAnimator W;
    public Drawable a;
    public ata a0;
    public final FrameLayout b;
    public final LinkedList b0;
    public final TextView c;
    public final LinkedList c0;
    public final FrameLayout d;
    public final ArrayList d0;
    public final c6 e;
    public float e0;
    public final ArrayList f;
    public int f0;
    public final js6 g0;
    public final FrameLayout h;
    public int h0;
    public d16 i0;
    public boolean j0;
    public ValueAnimator k0;
    public final int[] l0;
    public final d58 n;
    public final EditTextBoldCursor r;
    public final b58 s;
    public final o2a w;
    public final TextView x;
    public final TextView y;

    public g58(Context context) {
        super(context);
        int i;
        String M0 = rf6.M0(2131743263, null);
        int i2 = 0;
        this.K = 0;
        f45 f45Var = new f45();
        this.L = f45Var;
        en0 en0Var = new en0(f45Var, f45Var, f45Var);
        this.M = en0Var;
        ed9 ed9Var = new ed9(0, false);
        this.R = new Rect();
        this.b0 = new LinkedList();
        this.c0 = new LinkedList();
        this.d0 = new ArrayList();
        this.f0 = -12;
        this.g0 = new js6(this, (byte) 10);
        this.j0 = true;
        this.l0 = new int[2];
        setWillNotDraw(false);
        setVisibility(8);
        o2a o2aVar = new o2a(this, context);
        this.w = o2aVar;
        o2aVar.setWillNotDraw(false);
        addView(o2aVar, g2i.c(-1.0f, -1));
        en0Var.h = new xrf(o2aVar);
        en0Var.i = o2aVar;
        en0Var.g = ed9Var;
        ?? imageView = new ImageView(context);
        this.Q = imageView;
        imageView.f(2131624132, 58, 58, null);
        imageView.setAutoRepeat(false);
        addView((View) imageView, g2i.e(58, 58, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        o2aVar.addView(frameLayout, g2i.c(-1.0f, -1));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 18.33f);
        textView.setGravity(1);
        textView.setTypeface(pm.o());
        textView.setAlpha(0.0f);
        TextView m = qp8.m(frameLayout, textView, g2i.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 128.0f), context);
        this.y = m;
        m.setTextColor(-1);
        m.setTextSize(1, 15.0f);
        m.setGravity(1);
        m.setVisibility(4);
        o2aVar.addView(m, g2i.e(-2, -2, 17));
        b58 b58Var = new b58(this, context);
        this.s = b58Var;
        frameLayout.addView(b58Var, g2i.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 46.0f));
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
        editTextBoldCursor.setCursorSize(pm.M(32.0f));
        frameLayout.addView(editTextBoldCursor, g2i.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 0.0f));
        editTextBoldCursor.setOnEditorActionListener(new u6(this, (byte) 19));
        editTextBoldCursor.addTextChangedListener(new ez4(this, (byte) 17));
        editTextBoldCursor.setCustomSelectionActionModeCallback(new s48((byte) 1));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setImageResource(2131232543);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackgroundResource(2131230885);
        frameLayout.addView(imageView2, g2i.d(60, 60.0f, 85, 0.0f, 0.0f, 10.0f, 4.0f));
        imageView2.setContentDescription(rf6.M0(2131751277, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final g58 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                LinkedList linkedList;
                g58 g58Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                int i4;
                boolean z3;
                boolean z4;
                byte b = r2;
                g58 g58Var2 = this.b;
                switch (b) {
                    case 0:
                        g58Var2.n(false);
                        return;
                    case 1:
                        g58Var2.b();
                        return;
                    default:
                        LinkedList linkedList4 = g58Var2.c0;
                        LinkedList linkedList5 = g58Var2.b0;
                        b58 b58Var2 = g58Var2.s;
                        if (g58Var2.j0 && !g58Var2.T) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            int i5 = 4;
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b58Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b58Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b58Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b58Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b58Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b58Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b58Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b58Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b58Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b58Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    g58Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) b58Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    ArrayList arrayList2 = (ArrayList) b58Var2.b;
                                    z = false;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) b58Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        g58Var = g58Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            b58Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            qe4.g(e, true);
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
                                            g58 g58Var3 = g58Var2;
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
                                                fArr5[0] = b58Var2.d(i7);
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
                                                fArr10[0] = b58Var2.d(i7);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr10));
                                            } else {
                                                i4 = i7;
                                            }
                                            i7 = i4 + 1;
                                            linkedList5 = linkedList3;
                                            g58Var2 = g58Var3;
                                            i5 = 4;
                                            i6 = 1;
                                        }
                                        g58Var = g58Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i8 = 0; i8 < length; i8++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), property5, b58Var2.d(i8)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), property5, b58Var2.d(i8)));
                                        }
                                        zg0 zg0Var = (zg0) b58Var2.f;
                                        if (zg0Var != null) {
                                            pm.r(zg0Var);
                                            b58Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) b58Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        b58Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) b58Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) b58Var2.e).addListener(new a58(b58Var2, (byte) 1));
                                        ((AnimatorSet) b58Var2.e).start();
                                        ((g58) b58Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            g58 g58Var4 = g58Var;
                            if (intValue != 11) {
                                Drawable drawable = g58Var4.a;
                                if (drawable instanceof vk7) {
                                    vk7 vk7Var = (vk7) drawable;
                                    vk7Var.A = null;
                                    vk7Var.A();
                                    float f = vk7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            vk7Var.z();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        vk7Var.y(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            g58Var4.a(vk7Var);
                                        } else {
                                            LinkedList linkedList6 = linkedList2;
                                            linkedList6.offer(new pv6(g58Var4, z3, vk7Var, (byte) 7));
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
                                            Collections.sort(arrayList5, new eh7((byte) 9));
                                            int size2 = arrayList5.size();
                                            for (int i11 = z; i11 < size2; i11++) {
                                                linkedList7.remove(((Integer) arrayList5.get(i11)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) b58Var2.d).length() == 4) {
                                g58Var4.n(z);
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
        frameLayout.addView(imageView3, g2i.d(60, 60.0f, 83, 10.0f, 0.0f, 0.0f, 4.0f));
        imageView3.setContentDescription(rf6.M0(2131754877, null));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final g58 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                LinkedList linkedList;
                g58 g58Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                int i4;
                boolean z3;
                boolean z4;
                byte b = r2;
                g58 g58Var2 = this.b;
                switch (b) {
                    case 0:
                        g58Var2.n(false);
                        return;
                    case 1:
                        g58Var2.b();
                        return;
                    default:
                        LinkedList linkedList4 = g58Var2.c0;
                        LinkedList linkedList5 = g58Var2.b0;
                        b58 b58Var2 = g58Var2.s;
                        if (g58Var2.j0 && !g58Var2.T) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            int i5 = 4;
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b58Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b58Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b58Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b58Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b58Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b58Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b58Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b58Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b58Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b58Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    g58Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) b58Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    ArrayList arrayList2 = (ArrayList) b58Var2.b;
                                    z = false;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) b58Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        g58Var = g58Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            b58Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            qe4.g(e, true);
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
                                            g58 g58Var3 = g58Var2;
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
                                                fArr5[0] = b58Var2.d(i7);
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
                                                fArr10[0] = b58Var2.d(i7);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr10));
                                            } else {
                                                i4 = i7;
                                            }
                                            i7 = i4 + 1;
                                            linkedList5 = linkedList3;
                                            g58Var2 = g58Var3;
                                            i5 = 4;
                                            i6 = 1;
                                        }
                                        g58Var = g58Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i8 = 0; i8 < length; i8++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), property5, b58Var2.d(i8)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), property5, b58Var2.d(i8)));
                                        }
                                        zg0 zg0Var = (zg0) b58Var2.f;
                                        if (zg0Var != null) {
                                            pm.r(zg0Var);
                                            b58Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) b58Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        b58Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) b58Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) b58Var2.e).addListener(new a58(b58Var2, (byte) 1));
                                        ((AnimatorSet) b58Var2.e).start();
                                        ((g58) b58Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    g58Var = g58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            g58 g58Var4 = g58Var;
                            if (intValue != 11) {
                                Drawable drawable = g58Var4.a;
                                if (drawable instanceof vk7) {
                                    vk7 vk7Var = (vk7) drawable;
                                    vk7Var.A = null;
                                    vk7Var.A();
                                    float f = vk7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            vk7Var.z();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        vk7Var.y(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            g58Var4.a(vk7Var);
                                        } else {
                                            LinkedList linkedList6 = linkedList2;
                                            linkedList6.offer(new pv6(g58Var4, z3, vk7Var, (byte) 7));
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
                                            Collections.sort(arrayList5, new eh7((byte) 9));
                                            int size2 = arrayList5.size();
                                            for (int i11 = z; i11 < size2; i11++) {
                                                linkedList7.remove(((Integer) arrayList5.get(i11)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) b58Var2.d).length() == 4) {
                                g58Var4.n(z);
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
        frameLayout.addView(view, g2i.a(-1.0f, 1.0f / pm.p, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        o2aVar.addView(frameLayout2, g2i.e(-1, -1, 51));
        c6 c6Var = new c6(context, (byte) 26);
        this.e = c6Var;
        c6Var.setClipChildren(false);
        frameLayout2.addView(c6Var, g2i.e(-2, -2, 17));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b = frameLayout3;
        c6Var.addView(frameLayout3, g2i.e(-2, -2, 49));
        TextView k = dd8.k(context, 1, 15.0f);
        k.setTypeface(pm.o());
        k.setTextColor(-1);
        k.setText(M0);
        TextView m2 = qp8.m(frameLayout3, k, g2i.d(-2, -2.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f), context);
        this.c = m2;
        m2.setTextSize(1, 14.0f);
        m2.setTextColor(-1);
        m2.setText((CharSequence) null);
        frameLayout3.addView(m2, g2i.d(-2, -2.0f, 49, 0.0f, 23.0f, 0.0f, 0.0f));
        this.f = new ArrayList(10);
        while (true) {
            if (i2 >= 12) {
                break;
            }
            d58 d58Var = new d58(context);
            u8i.b(d58Var, 0.15f, 1.5f);
            d58Var.setTag(Integer.valueOf(i2));
            int[] iArr = m0;
            if (i2 == 11) {
                d58Var.setBackground(f(d58Var));
                int M = pm.M(30.0f);
                d58Var.setForeground(ave.h0(M, M, M, M, 0, 654311423, 654311423));
                d58Var.setImage(2131231107);
                d58Var.setOnLongClickListener(new lu(this, (byte) 8));
                d58Var.setContentDescription(rf6.M0(2131754916, null));
                d58Var.setNextFocusForwardId(2131296594);
                d58Var.setAccessibilityTraversalBefore(2131296594);
            } else if (i2 == 10) {
                this.n = d58Var;
                d58Var.setBackground(f(d58Var));
                int M2 = pm.M(30.0f);
                d58Var.setForeground(ave.h0(M2, M2, M2, M2, 0, 654311423, 654311423));
                d58Var.setContentDescription(rf6.M0(2131754877, null));
                d58Var.setImage(2131231198);
                d58Var.setNextFocusForwardId(2131296595);
                d58Var.setAccessibilityTraversalBefore(2131296595);
            } else {
                d58Var.setBackground(f(d58Var));
                int M3 = pm.M(30.0f);
                d58Var.setForeground(ave.h0(M3, M3, M3, M3, 0, 654311423, 654311423));
                d58Var.setContentDescription(i2 + "");
                d58Var.setNum(i2);
                if (i2 == 0) {
                    d58Var.setNextFocusForwardId(2131296604);
                    d58Var.setAccessibilityTraversalBefore(2131296604);
                } else if (i2 == 9) {
                    if (g()) {
                        d58Var.setNextFocusForwardId(2131296606);
                        d58Var.setAccessibilityTraversalBefore(2131296606);
                    } else {
                        d58Var.setNextFocusForwardId(2131296594);
                        d58Var.setAccessibilityTraversalBefore(2131296594);
                    }
                } else {
                    int i3 = iArr[i2 + 1];
                    d58Var.setNextFocusForwardId(i3);
                    d58Var.setAccessibilityTraversalBefore(i3);
                }
            }
            d58Var.setId(iArr[i2]);
            d58Var.setOnClickListener(new View.OnClickListener(this) {
                public final g58 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    LinkedList linkedList;
                    g58 g58Var;
                    LinkedList linkedList2;
                    boolean z;
                    boolean z2;
                    LinkedList linkedList3;
                    int i32;
                    int i4;
                    boolean z3;
                    boolean z4;
                    byte b = r2;
                    g58 g58Var2 = this.b;
                    switch (b) {
                        case 0:
                            g58Var2.n(false);
                            return;
                        case 1:
                            g58Var2.b();
                            return;
                        default:
                            LinkedList linkedList4 = g58Var2.c0;
                            LinkedList linkedList5 = g58Var2.b0;
                            b58 b58Var2 = g58Var2.s;
                            if (g58Var2.j0 && !g58Var2.T) {
                                int intValue = ((Integer) view2.getTag()).intValue();
                                int i5 = 4;
                                switch (intValue) {
                                    case 0:
                                        linkedList = linkedList4;
                                        g58Var = g58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        b58Var2.a("0");
                                        z2 = z;
                                        break;
                                    case 1:
                                        linkedList = linkedList4;
                                        g58Var = g58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        b58Var2.a("1");
                                        z2 = z;
                                        break;
                                    case 2:
                                        linkedList = linkedList4;
                                        g58Var = g58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        b58Var2.a("2");
                                        z2 = z;
                                        break;
                                    case 3:
                                        linkedList = linkedList4;
                                        g58Var = g58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        b58Var2.a("3");
                                        z2 = z;
                                        break;
                                    case 4:
                                        linkedList = linkedList4;
                                        g58Var = g58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        b58Var2.a("4");
                                        z2 = z;
                                        break;
                                    case 5:
                                        linkedList = linkedList4;
                                        g58Var = g58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        b58Var2.a("5");
                                        z2 = z;
                                        break;
                                    case 6:
                                        linkedList = linkedList4;
                                        g58Var = g58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        b58Var2.a("6");
                                        z2 = z;
                                        break;
                                    case 7:
                                        linkedList = linkedList4;
                                        g58Var = g58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        b58Var2.a("7");
                                        z2 = z;
                                        break;
                                    case 8:
                                        linkedList = linkedList4;
                                        g58Var = g58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        b58Var2.a("8");
                                        z2 = z;
                                        break;
                                    case 9:
                                        linkedList = linkedList4;
                                        g58Var = g58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        b58Var2.a("9");
                                        z2 = z;
                                        break;
                                    case 10:
                                        linkedList = linkedList4;
                                        g58Var = g58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        g58Var.b();
                                        z2 = z;
                                        break;
                                    case 11:
                                        ArrayList arrayList = (ArrayList) b58Var2.c;
                                        Property property = View.TRANSLATION_Y;
                                        Property property2 = View.ALPHA;
                                        Property property3 = View.SCALE_Y;
                                        Property property4 = View.SCALE_X;
                                        ArrayList arrayList2 = (ArrayList) b58Var2.b;
                                        z = false;
                                        Property property5 = View.TRANSLATION_X;
                                        StringBuilder sb = (StringBuilder) b58Var2.d;
                                        if (sb.length() == 0) {
                                            linkedList = linkedList4;
                                            g58Var = g58Var2;
                                            linkedList2 = linkedList5;
                                            z2 = z;
                                            break;
                                        } else {
                                            try {
                                                b58Var2.performHapticFeedback(3);
                                            } catch (Exception e) {
                                                qe4.g(e, true);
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
                                                g58 g58Var3 = g58Var2;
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
                                                    fArr5[0] = b58Var2.d(i7);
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
                                                    fArr10[0] = b58Var2.d(i7);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr10));
                                                } else {
                                                    i4 = i7;
                                                }
                                                i7 = i4 + 1;
                                                linkedList5 = linkedList3;
                                                g58Var2 = g58Var3;
                                                i5 = 4;
                                                i6 = 1;
                                            }
                                            g58Var = g58Var2;
                                            linkedList2 = linkedList5;
                                            if (length == 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            for (int i8 = 0; i8 < length; i8++) {
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), property5, b58Var2.d(i8)));
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), property5, b58Var2.d(i8)));
                                            }
                                            zg0 zg0Var = (zg0) b58Var2.f;
                                            if (zg0Var != null) {
                                                pm.r(zg0Var);
                                                b58Var2.f = null;
                                            }
                                            AnimatorSet animatorSet = (AnimatorSet) b58Var2.e;
                                            if (animatorSet != null) {
                                                animatorSet.cancel();
                                            }
                                            AnimatorSet animatorSet2 = new AnimatorSet();
                                            b58Var2.e = animatorSet2;
                                            animatorSet2.setDuration(150L);
                                            ((AnimatorSet) b58Var2.e).playTogether(arrayList3);
                                            ((AnimatorSet) b58Var2.e).addListener(new a58(b58Var2, (byte) 1));
                                            ((AnimatorSet) b58Var2.e).start();
                                            ((g58) b58Var2.h).e();
                                            z2 = true;
                                            break;
                                        }
                                    default:
                                        linkedList = linkedList4;
                                        g58Var = g58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        z2 = z;
                                        break;
                                }
                                g58 g58Var4 = g58Var;
                                if (intValue != 11) {
                                    Drawable drawable = g58Var4.a;
                                    if (drawable instanceof vk7) {
                                        vk7 vk7Var = (vk7) drawable;
                                        vk7Var.A = null;
                                        vk7Var.A();
                                        float f = vk7Var.f;
                                        if (intValue == 10) {
                                            if (z2) {
                                                vk7Var.z();
                                                z4 = true;
                                            } else {
                                                z4 = z;
                                            }
                                            z3 = z;
                                        } else {
                                            z3 = true;
                                            vk7Var.y(true);
                                            z4 = true;
                                        }
                                        if (z4) {
                                            if (f >= 1.0f) {
                                                g58Var4.a(vk7Var);
                                            } else {
                                                LinkedList linkedList6 = linkedList2;
                                                linkedList6.offer(new pv6(g58Var4, z3, vk7Var, (byte) 7));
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
                                                Collections.sort(arrayList5, new eh7((byte) 9));
                                                int size2 = arrayList5.size();
                                                for (int i11 = z; i11 < size2; i11++) {
                                                    linkedList7.remove(((Integer) arrayList5.get(i11)).intValue());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (((StringBuilder) b58Var2.d).length() == 4) {
                                    g58Var4.n(z);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            });
            this.f.add(d58Var);
            i2++;
        }
        for (i = 11; i >= 0; i--) {
            this.e.addView((FrameLayout) this.f.get(i), g2i.e(60, 60, 51));
        }
        c();
    }

    public final void a(vk7 vk7Var) {
        ata ataVar = this.a0;
        if (ataVar != null && ataVar.f) {
            ataVar.d();
        }
        dn4 dn4Var = new dn4(0.0f);
        vk7Var.A = new kv7(dn4Var, (byte) 9);
        vk7Var.A();
        ata ataVar2 = new ata(dn4Var);
        ataVar2.m = vp1.k(100.0f, 300.0f, 1.0f);
        this.a0 = ataVar2;
        ataVar2.a(new f31(this, vk7Var, (byte) 4));
        this.a0.b(new e30(vk7Var, (byte) 9));
        this.a0.h();
    }

    public final void b() {
        Activity X;
        j58 j58Var;
        if (!this.T && (X = pm.X(getContext())) != null && this.n.getVisibility() == 0 && !a.x) {
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                ArrayList arrayList = launchActivity.D0;
                if (arrayList.isEmpty() && (j58Var = launchActivity.C0) != null) {
                    if (this != j58Var.b) {
                        return;
                    }
                } else if (c50.g(1, arrayList) != this) {
                    return;
                }
            }
            try {
                if (new xk0(new wk0(getContext(), (byte) 0)).a(15) == 0 && axh.d() && !axh.a()) {
                    jt2 jt2Var = new jt2(LaunchActivity.N1, re.k(getContext()), new gq0(this, (byte) 1));
                    al0 al0Var = new al0();
                    al0Var.a = rf6.M0(2131743263, null);
                    al0Var.c = rf6.M0(2131743205, null);
                    al0Var.d = (byte) 15;
                    jt2Var.b(al0Var.a(), null);
                    o(false);
                }
            } catch (Exception e) {
                qe4.g(e, true);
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
        d58 d58Var = this.n;
        d58Var.setVisibility(i);
        if (oia.p == 1) {
            this.I.setVisibility(d58Var.getVisibility());
        }
        if (oia.p == 1) {
            i2 = 2131751039;
        } else if (g) {
            i2 = 2131751040;
        } else {
            i2 = 2131751041;
        }
        this.c.setText(rf6.M0(i2, null));
    }

    public final void d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > oia.s) {
            long j = oia.r - (elapsedRealtime - oia.s);
            oia.r = j;
            if (j < 0) {
                oia.r = 0L;
            }
        }
        oia.s = elapsedRealtime;
        oia.z();
        long j2 = oia.r;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        EditTextBoldCursor editTextBoldCursor = this.r;
        FrameLayout frameLayout = this.h;
        js6 js6Var = this.g0;
        TextView textView = this.y;
        if (i > 0) {
            int max = Math.max(1, (int) Math.ceil(j2 / 1000.0d));
            if (max != this.h0) {
                textView.setText(rf6.a0(null, null, 2131743448, rf6.G(max, "Seconds", new Object[0])));
                this.h0 = max;
            }
            if (textView.getVisibility() != 0) {
                textView.setVisibility(0);
                frameLayout.setVisibility(4);
                o(false);
                pm.x1(editTextBoldCursor);
            }
            pm.r(js6Var);
            pm.i3(js6Var, 100L);
            return;
        }
        pm.r(js6Var);
        if (textView.getVisibility() == 0) {
            textView.setVisibility(4);
            frameLayout.setVisibility(0);
            o(true);
            if (oia.p == 1) {
                pm.J3(editTextBoldCursor);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.S1) {
            c();
            if (((Boolean) objArr[0]).booleanValue() && oia.v) {
                b();
            }
        } else if (i == ws7.q0 && objArr[0] != this) {
            setVisibility(8);
            j();
        }
    }

    public final void e() {
        boolean z;
        float f;
        float f2;
        b58 b58Var = this.s;
        if (b58Var != null && ((StringBuilder) b58Var.d).length() <= 0) {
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
            qp8.u(scaleX.scaleY(f3), t43.h, 320L);
        }
    }

    public final f58 f(d58 d58Var) {
        hn0 hn0Var = new hn0(null);
        hn0Var.e = new xi7((byte) 29);
        if (Build.VERSION.SDK_INT < 29) {
            hn0Var.f(1308622847, 1308622847);
            hn0Var.e(452984831, 452984831);
            float O = pm.O(1.0f);
            float O2 = pm.O(0.6666667f);
            hn0Var.f = O;
            hn0Var.h = O2;
        }
        cn0 c = this.M.c(d58Var, hn0Var, true);
        c.s(pm.M(30.0f));
        return new f58(c);
    }

    public final boolean g() {
        if (pm.X(getContext()) != null && oia.B) {
            try {
                Context context = a.b;
                if (mk4.b(context) && mk4.a(context) && axh.d()) {
                    if (!axh.a()) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                qe4.g(th, true);
            }
        }
        return false;
    }

    public final boolean i() {
        d16 d16Var = this.i0;
        if (d16Var != null && d16Var.c()) {
            pm.x1(this.r);
            return false;
        }
        return true;
    }

    public final void k() {
        pm.r(this.g0);
    }

    public final void l() {
        if (!this.T) {
            d();
            if (this.y.getVisibility() != 0) {
                if (oia.p == 1) {
                    EditTextBoldCursor editTextBoldCursor = this.r;
                    if (editTextBoldCursor != null) {
                        editTextBoldCursor.requestFocus();
                        pm.J3(editTextBoldCursor);
                    }
                    pm.i3(new u48(this, (byte) 0), 200L);
                }
                b();
            }
        }
    }

    public final void m(boolean z, int i, int i2, b36 b36Var) {
        View currentFocus;
        boolean z2;
        qf0 qf0Var;
        int i3;
        int i4;
        if (getVisibility() != 0) {
            this.T = false;
        }
        c();
        d();
        Activity X = pm.X(getContext());
        int i5 = oia.p;
        TextView textView = this.y;
        EditTextBoldCursor editTextBoldCursor = this.r;
        if (i5 == 1) {
            if (!z && textView.getVisibility() != 0 && editTextBoldCursor != null) {
                editTextBoldCursor.requestFocus();
                pm.J3(editTextBoldCursor);
            }
        } else if (X != null && (currentFocus = X.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
            pm.x1(X.getCurrentFocus());
        }
        if (getVisibility() == 0) {
            return;
        }
        setTranslationY(0.0f);
        this.a = null;
        boolean z3 = ave.q0() instanceof vk7;
        o2a o2aVar = this.w;
        if (z3) {
            z2 = !ave.I.o();
            this.a = ave.q0();
            o2aVar.setBackgroundColor(-1090519040);
        } else {
            if (ave.V && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(ave.I0()) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(ave.I0())) {
                vue vueVar = ave.I.m0;
                if (vueVar != null && (i3 = vueVar.d) != 0 && (i4 = vueVar.e) != 0) {
                    qf0Var = new qf0(qf0.c(vueVar.h), new int[]{i3, i4});
                } else {
                    qf0Var = null;
                }
                this.a = qf0Var;
                if (qf0Var == null) {
                    this.a = ave.q0();
                }
                if (this.a instanceof qf0) {
                    o2aVar.setBackgroundColor(570425344);
                } else {
                    o2aVar.setBackgroundColor(-1090519040);
                }
            } else {
                if (!"d".equals(ave.I0())) {
                    String I0 = ave.I0();
                    if (!ave.g0 && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(I0) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(I0)) {
                        Drawable q0 = ave.q0();
                        this.a = q0;
                        if (q0 instanceof qf0) {
                            o2aVar.setBackgroundColor(570425344);
                        } else if (q0 != null) {
                            o2aVar.setBackgroundColor(-1090519040);
                        } else {
                            o2aVar.setBackgroundColor(-11436898);
                        }
                    }
                }
                o2aVar.setBackgroundColor(-11436898);
            }
            z2 = false;
        }
        Drawable drawable = this.a;
        if (drawable instanceof vk7) {
            vk7 vk7Var = (vk7) drawable;
            int[] iArr = vk7Var.a;
            if (z2) {
                int[] iArr2 = new int[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    iArr2[i6] = ave.a(0.14f, 0.0f, iArr[i6]);
                }
                iArr = iArr2;
            }
            this.a = new vk7(false, iArr[0], iArr[1], iArr[2], iArr[3]);
            if (vk7Var.t != null && vk7Var.s < 0) {
                o2aVar.setBackgroundColor(2130706432);
            } else {
                o2aVar.setBackgroundColor(570425344);
            }
            ((vk7) this.a).t(o2aVar);
        }
        this.x.setText(rf6.M0(2131754185, null));
        int i7 = oia.p;
        ImageView imageView = this.I;
        ImageView imageView2 = this.H;
        c6 c6Var = this.e;
        b58 b58Var = this.s;
        if (i7 == 0) {
            if (textView.getVisibility() != 0) {
                c6Var.setVisibility(0);
            }
            editTextBoldCursor.setVisibility(8);
            b58Var.setVisibility(0);
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
        } else if (i7 == 1) {
            editTextBoldCursor.setFilters(new InputFilter[0]);
            editTextBoldCursor.setInputType(129);
            c6Var.setVisibility(8);
            editTextBoldCursor.setFocusable(true);
            editTextBoldCursor.setFocusableInTouchMode(true);
            editTextBoldCursor.setVisibility(0);
            b58Var.setVisibility(8);
            imageView2.setVisibility(0);
            imageView.setVisibility(this.n.getVisibility());
        }
        setVisibility(0);
        editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor.setText("");
        b58Var.c(false);
        if (z) {
            setAlpha(0.0f);
            getViewTreeObserver().addOnGlobalLayoutListener(new z48(this, i, i2, b36Var));
            requestLayout();
        } else {
            setAlpha(1.0f);
            this.e0 = 1.0f;
            h(1.0f);
            d79 d79Var = this.Q;
            d79Var.setScaleX(1.0f);
            d79Var.setScaleY(1.0f);
            d79Var.i();
            d79Var.getAnimatedDrawable().J(38, false, false);
            if (b36Var != null) {
                b36Var.run();
            }
        }
        setOnTouchListener(new n42((byte) 11));
    }

    public final void n(boolean z) {
        String str;
        if (!this.T && getVisibility() == 0) {
            EditTextBoldCursor editTextBoldCursor = this.r;
            if (!z) {
                if (oia.r <= 0) {
                    int i = oia.p;
                    b58 b58Var = this.s;
                    if (i == 0) {
                        str = ((StringBuilder) b58Var.d).toString();
                    } else if (i != 1) {
                        str = "";
                    } else {
                        str = editTextBoldCursor.getText().toString();
                    }
                    int length = str.length();
                    FrameLayout frameLayout = this.b;
                    dy0 dy0Var = dy0.NOTIFICATION_ERROR;
                    if (length == 0) {
                        dy0Var.a();
                        int i2 = -this.f0;
                        this.f0 = i2;
                        pm.F3(i2, frameLayout, null);
                        return;
                    } else if (!oia.g(str)) {
                        oia.r();
                        if (oia.r > 0) {
                            d();
                        }
                        editTextBoldCursor.setText("");
                        b58Var.c(true);
                        dy0Var.a();
                        int i3 = -this.f0;
                        this.f0 = i3;
                        pm.F3(i3, frameLayout, null);
                        Drawable drawable = this.a;
                        if (drawable instanceof vk7) {
                            vk7 vk7Var = (vk7) drawable;
                            LinkedList linkedList = this.b0;
                            linkedList.clear();
                            LinkedList linkedList2 = this.c0;
                            linkedList2.clear();
                            ata ataVar = this.a0;
                            if (ataVar != null && ataVar.f) {
                                linkedList.offer(new tk7(vk7Var, (byte) 2));
                                linkedList2.offer(Boolean.FALSE);
                                return;
                            }
                            vk7Var.p(true);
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
            oia.t = 0;
            editTextBoldCursor.clearFocus();
            pm.x1(editTextBoldCursor);
            if (axh.d() && axh.a()) {
                try {
                    axh.c().deleteEntry("tmessages_passcode");
                } catch (KeyStoreException e) {
                    qe4.g(e, true);
                }
                axh.c = null;
                axh.b(false);
            }
            oia.v = false;
            oia.z();
            ws7.e().k(ws7.p0, new Object[0]);
            setOnTouchListener(null);
            e58 e58Var = this.S;
            if (e58Var != null) {
                e58Var.c(this);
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
            d79 d79Var = this.Q;
            d79Var.getAnimatedDrawable().L(71);
            d79Var.getAnimatedDrawable().J(37, false, false);
            d79Var.d();
            pm.h3(new u48(this, (byte) 1));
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
        ofFloat.addUpdateListener(new v48(this, (byte) 1));
        this.k0.addListener(new ij4(this, z, (byte) 18));
        this.k0.setInterpolator(t43.h);
        this.k0.setDuration(320L);
        this.k0.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.e().b(this, ws7.S1);
        ws7.e().b(this, ws7.q0);
        if (this.i0 == null && (getParent() instanceof View)) {
            this.i0 = new d16((View) getParent(), false, new i87(this, (byte) 10));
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
        ws7.e().n(this, ws7.S1);
        ws7.e().n(this, ws7.q0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        View rootView = getRootView();
        int height = (rootView.getHeight() - pm.m) - pm.s1(rootView);
        Rect rect = this.R;
        getWindowVisibleDisplayFrame(rect);
        this.K = height - (rect.bottom - rect.top);
        if (oia.p == 1 && (pm.S1() || getContext().getResources().getConfiguration().orientation != 2)) {
            FrameLayout frameLayout = this.h;
            if (frameLayout.getTag() != null) {
                i5 = ((Integer) frameLayout.getTag()).intValue();
            } else {
                i5 = 0;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams.topMargin = ((i5 + layoutParams.height) - (this.K / 2)) - pm.m;
            frameLayout.setLayoutParams(layoutParams);
        }
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.x;
        int[] iArr = this.l0;
        textView.getLocationInWindow(iArr);
        boolean S1 = pm.S1();
        d79 d79Var = this.Q;
        if (!S1 && getContext().getResources().getConfiguration().orientation == 2) {
            int M = iArr[1] - pm.M(100.0f);
            this.P = M;
            d79Var.setTranslationY(M);
            return;
        }
        int M2 = iArr[1] - pm.M(100.0f);
        this.P = M2;
        d79Var.setTranslationY(M2);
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
        int i8 = pm.q.y;
        int M = pm.M(28.0f);
        int M2 = pm.M(16.0f);
        int M3 = pm.M(60.0f);
        if (!pm.S1() && getContext().getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        View view = this.J;
        if (view != null) {
            if (oia.p == 1) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            view.setVisibility(i7);
        }
        c6 c6Var = this.e;
        FrameLayout frameLayout = this.d;
        FrameLayout frameLayout2 = this.h;
        d79 d79Var = this.Q;
        if (z) {
            if (oia.p == 0) {
                f3 = 29.0f;
                f4 = size / 2.0f;
            } else {
                f3 = 29.0f;
                f4 = size;
            }
            d79Var.setTranslationX((f4 / 2.0f) - pm.M(f3));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            if (oia.p == 0) {
                i5 = size / 2;
            } else {
                i5 = size;
            }
            layoutParams.width = i5;
            layoutParams.height = pm.M(180.0f);
            int E = qp8.E(140.0f, i8, 2);
            if (oia.p == 0) {
                i6 = pm.M(40.0f);
            } else {
                i6 = 0;
            }
            layoutParams.topMargin = E + i6;
            frameLayout2.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams2.height = i8;
            int i9 = size / 2;
            layoutParams2.leftMargin = i9;
            layoutParams2.topMargin = pm.m;
            layoutParams2.width = i9;
            frameLayout.setLayoutParams(layoutParams2);
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) c6Var.getLayoutParams();
            layoutParams3.height = (M2 * 3) + pm.M(82.0f) + (M3 << 2);
            layoutParams3.width = (M3 * 3) + (M << 1);
            layoutParams3.gravity = 17;
            c6Var.setLayoutParams(layoutParams3);
            f = 82.0f;
        } else {
            d79Var.setTranslationX((size / 2.0f) - pm.M(29.0f));
            int i10 = pm.m;
            if (pm.S1()) {
                if (size > pm.M(498.0f)) {
                    i3 = qp8.E(498.0f, size, 2);
                    size = pm.M(498.0f);
                } else {
                    i3 = 0;
                }
                f = 82.0f;
                if (i8 > pm.M(528.0f)) {
                    i10 = qp8.E(528.0f, i8, 2);
                    i8 = pm.M(528.0f);
                }
            } else {
                f = 82.0f;
                i3 = 0;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            int i11 = i8 / 3;
            if (oia.p == 0) {
                i4 = pm.M(40.0f);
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
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) c6Var.getLayoutParams();
            layoutParams5.height = (M2 * 3) + pm.M(f) + (M3 << 2);
            layoutParams5.width = (M3 * 3) + (M << 1);
            if (pm.S1()) {
                layoutParams5.gravity = 17;
            } else {
                layoutParams5.gravity = 49;
            }
            c6Var.setLayoutParams(layoutParams5);
            int i13 = i8 - layoutParams5.height;
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams6.leftMargin = i3;
            if (pm.S1()) {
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
        int M4 = pm.M(f2);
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

    public void setDelegate(e58 e58Var) {
        this.S = e58Var;
    }

    public void j() {
    }

    public void h(float f) {
    }
}
