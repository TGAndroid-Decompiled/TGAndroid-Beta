package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class j15 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public ValueAnimator F;
    public q9d G;
    public z41 H;
    public v45 I;
    public final int a;
    public final im9 b;
    public final oh0 c;
    public final ayb d;
    public final int e;
    public final jl9 f;
    public final FrameLayout g;
    public final f15 h;
    public final t15 i;
    public final LinearLayout j;
    public final TextView k;
    public final TextView l;
    public final EditTextBoldCursor m;
    public final TextView n;
    public final ImageView o;
    public final ImageView p;
    public int q;
    public final q9d r;
    public final q9d s;
    public final q9d t;
    public final q9d u;
    public final q9d v;
    public final h15 w;
    public final xl4 x;
    public String z;
    public String y = "";
    public boolean E = true;
    public final a15 J = new a15(this, (byte) 5);

    public j15(im9 im9Var, oh0 oh0Var, ayb aybVar, jl9 jl9Var) {
        pd3 pd3Var = new pd3(this, (byte) 10);
        this.b = im9Var;
        this.c = oh0Var;
        this.d = aybVar;
        int currentAccount = im9Var.getCurrentAccount();
        this.e = currentAccount;
        this.f = jl9Var;
        Activity parentActivity = im9Var.getParentActivity();
        xm0 l = s4e.l(aybVar);
        int ceil = (int) Math.ceil(Math.abs(l.r) + (l.n * 3.5f));
        this.a = ceil;
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        int M = bm.M(6.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setMinimumWidth(bm.M(58.0f));
        rm0 c = oh0Var.d.c(frameLayout, s4e.l(aybVar), false);
        c.s(bm.M(23.0f));
        c.r(M);
        frameLayout.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.j = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
        this.k = b(parentActivity, 2131232786);
        this.l = b(parentActivity, 2131231963);
        linearLayout.addView(this.k, j3f.r(-2, -2, 5));
        linearLayout.addView(this.l, j3f.t(-2, -2, 5, 0, 1, 0, 0));
        frameLayout.addView(linearLayout, j3f.c(-1.0f, -2));
        t9f.b(frameLayout, 0.04f, 1.5f);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final j15 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                boolean z2 = false;
                byte b2 = 2;
                j15 j15Var = this.b;
                switch (b) {
                    case 0:
                        im9 im9Var2 = j15Var.b;
                        lva simpleMenuOverlay = im9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) j15Var.r.a).isAttachedToWindow()) {
                            t06 K = t06.K(im9Var2, (LinearLayout) j15Var.r.a);
                            final im9 im9Var3 = j15Var.f.a;
                            yl9 yl9Var = im9Var3.d;
                            xl9 xl9Var = yl9Var.q;
                            xl9[] xl9VarArr = {xl9.d, xl9.b, xl9.c, xl9.e};
                            int[] iArr = {2131749670, 2131749668, 2131749667, 2131749669};
                            int i = 0;
                            while (i < 4) {
                                xl9 xl9Var2 = xl9VarArr[i];
                                if (xl9Var == xl9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new ek9(im9Var3, xl9Var2, (byte) 8), ii6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((yl9Var.f() ? 1 : 0) + (yl9Var.g() ? 1 : 0) + (yl9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final va8 va8Var = new va8(im9Var3, K, c8VarArr, (byte) 28);
                                if (yl9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r3;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749368, null), yl9Var.t);
                                    c8VarArr[b4] = K.B();
                                }
                                if (yl9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r3;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749370, null), yl9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (yl9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749367, null), yl9Var.u);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                z41 z41Var = j15Var.H;
                                if (z41Var == null) {
                                    z41Var = new z41(j15Var, (LinearLayout) j15Var.r.a, simpleMenuOverlay);
                                    j15Var.H = z41Var;
                                }
                                K.p = new ky0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(z41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        j15Var.c(j15Var.s, 1);
                        return;
                    case 2:
                        j15Var.c(j15Var.t, 2);
                        return;
                    case 3:
                        j15Var.c(j15Var.u, 3);
                        return;
                    case 4:
                        j15Var.c(j15Var.v, 4);
                        return;
                    case 5:
                        ayb aybVar2 = j15Var.d;
                        FrameLayout frameLayout2 = j15Var.g;
                        im9 im9Var4 = j15Var.b;
                        if (!j15Var.m.hasFocus()) {
                            t06 K2 = t06.K(im9Var4, frameLayout2);
                            K2.b(2131231659, ii6.M0(2131749677, null), new a15(j15Var, (byte) 2), false);
                            K2.b(2131232508, ii6.M0(2131749678, null), new a15(j15Var, (byte) 3), false);
                            v45 v45Var = j15Var.I;
                            if (v45Var == null) {
                                v45Var = new v45(j15Var.c, new i15(s4e.l(aybVar2)), aybVar2, bm.M(6.0f));
                                j15Var.I = v45Var;
                            }
                            if (!v45Var.d(frameLayout2, j15Var.j, im9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        j15Var.j();
                        j15Var.g();
                        bm.w1(j15Var.m);
                        j15Var.f.a.d0();
                        return;
                    default:
                        int length = j15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor = j15Var.m;
                        if (length > 0) {
                            editTextBoldCursor.setText("");
                            return;
                        }
                        bm.w1(editTextBoldCursor);
                        j15Var.g();
                        return;
                }
            }
        });
        this.g = frameLayout;
        f15 f15Var = new f15(this, parentActivity, ceil);
        tm0 tm0Var = oh0Var.c;
        rm0 c2 = tm0Var.c(f15Var, s4e.l(aybVar), false);
        c2.s(bm.M(18.0f));
        c2.r(ceil);
        f15Var.setBackground(c2);
        f15Var.setOrientation(1);
        f15Var.setPadding(bm.M(7.0f) + ceil, bm.M(4.0f) + ceil, ceil, bm.M(7.0f) + ceil);
        f15Var.setClickable(true);
        FrameLayout frameLayout2 = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        this.p = imageView;
        imageView.setImageResource(2131232531);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        frameLayout2.addView(imageView, j3f.d(24, 24.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        this.m = editTextBoldCursor;
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setHint(ii6.M0(2131749675, null));
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new d7(this, (byte) 25));
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 12));
        editTextBoldCursor.setOnFocusChangeListener(new e15(this, editTextBoldCursor, (byte) 0));
        frameLayout2.addView(editTextBoldCursor, j3f.d(-1, -1.0f, 119, 37.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        this.n.setTypeface(bm.o());
        this.n.setGravity(17);
        this.n.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        this.n.setText(ii6.M0(2131752060, null));
        this.n.setVisibility(8);
        t9f.a(this.n);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final j15 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                boolean z2 = false;
                byte b2 = 2;
                j15 j15Var = this.b;
                switch (b) {
                    case 0:
                        im9 im9Var2 = j15Var.b;
                        lva simpleMenuOverlay = im9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) j15Var.r.a).isAttachedToWindow()) {
                            t06 K = t06.K(im9Var2, (LinearLayout) j15Var.r.a);
                            final im9 im9Var3 = j15Var.f.a;
                            yl9 yl9Var = im9Var3.d;
                            xl9 xl9Var = yl9Var.q;
                            xl9[] xl9VarArr = {xl9.d, xl9.b, xl9.c, xl9.e};
                            int[] iArr = {2131749670, 2131749668, 2131749667, 2131749669};
                            int i = 0;
                            while (i < 4) {
                                xl9 xl9Var2 = xl9VarArr[i];
                                if (xl9Var == xl9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new ek9(im9Var3, xl9Var2, (byte) 8), ii6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((yl9Var.f() ? 1 : 0) + (yl9Var.g() ? 1 : 0) + (yl9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final va8 va8Var = new va8(im9Var3, K, c8VarArr, (byte) 28);
                                if (yl9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749368, null), yl9Var.t);
                                    c8VarArr[b4] = K.B();
                                }
                                if (yl9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749370, null), yl9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (yl9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749367, null), yl9Var.u);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                z41 z41Var = j15Var.H;
                                if (z41Var == null) {
                                    z41Var = new z41(j15Var, (LinearLayout) j15Var.r.a, simpleMenuOverlay);
                                    j15Var.H = z41Var;
                                }
                                K.p = new ky0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(z41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        j15Var.c(j15Var.s, 1);
                        return;
                    case 2:
                        j15Var.c(j15Var.t, 2);
                        return;
                    case 3:
                        j15Var.c(j15Var.u, 3);
                        return;
                    case 4:
                        j15Var.c(j15Var.v, 4);
                        return;
                    case 5:
                        ayb aybVar2 = j15Var.d;
                        FrameLayout frameLayout22 = j15Var.g;
                        im9 im9Var4 = j15Var.b;
                        if (!j15Var.m.hasFocus()) {
                            t06 K2 = t06.K(im9Var4, frameLayout22);
                            K2.b(2131231659, ii6.M0(2131749677, null), new a15(j15Var, (byte) 2), false);
                            K2.b(2131232508, ii6.M0(2131749678, null), new a15(j15Var, (byte) 3), false);
                            v45 v45Var = j15Var.I;
                            if (v45Var == null) {
                                v45Var = new v45(j15Var.c, new i15(s4e.l(aybVar2)), aybVar2, bm.M(6.0f));
                                j15Var.I = v45Var;
                            }
                            if (!v45Var.d(frameLayout22, j15Var.j, im9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        j15Var.j();
                        j15Var.g();
                        bm.w1(j15Var.m);
                        j15Var.f.a.d0();
                        return;
                    default:
                        int length = j15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = j15Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.w1(editTextBoldCursor2);
                        j15Var.g();
                        return;
                }
            }
        });
        frameLayout2.addView(this.n, j3f.d(-2, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        ImageView imageView2 = new ImageView(parentActivity);
        this.o = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this);
        f7Var.f = bm.M(6.0f);
        this.o.setImageDrawable(f7Var);
        this.o.setPadding(bm.M(18.66f), 0, bm.M(6.0f), 0);
        this.o.setContentDescription(ii6.M0(2131752058, null));
        this.o.setVisibility(8);
        this.o.setOnClickListener(new View.OnClickListener(this) {
            public final j15 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                boolean z2 = false;
                byte b2 = 2;
                j15 j15Var = this.b;
                switch (b) {
                    case 0:
                        im9 im9Var2 = j15Var.b;
                        lva simpleMenuOverlay = im9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) j15Var.r.a).isAttachedToWindow()) {
                            t06 K = t06.K(im9Var2, (LinearLayout) j15Var.r.a);
                            final im9 im9Var3 = j15Var.f.a;
                            yl9 yl9Var = im9Var3.d;
                            xl9 xl9Var = yl9Var.q;
                            xl9[] xl9VarArr = {xl9.d, xl9.b, xl9.c, xl9.e};
                            int[] iArr = {2131749670, 2131749668, 2131749667, 2131749669};
                            int i = 0;
                            while (i < 4) {
                                xl9 xl9Var2 = xl9VarArr[i];
                                if (xl9Var == xl9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new ek9(im9Var3, xl9Var2, (byte) 8), ii6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((yl9Var.f() ? 1 : 0) + (yl9Var.g() ? 1 : 0) + (yl9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final va8 va8Var = new va8(im9Var3, K, c8VarArr, (byte) 28);
                                if (yl9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749368, null), yl9Var.t);
                                    c8VarArr[b4] = K.B();
                                }
                                if (yl9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749370, null), yl9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (yl9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749367, null), yl9Var.u);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                z41 z41Var = j15Var.H;
                                if (z41Var == null) {
                                    z41Var = new z41(j15Var, (LinearLayout) j15Var.r.a, simpleMenuOverlay);
                                    j15Var.H = z41Var;
                                }
                                K.p = new ky0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(z41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        j15Var.c(j15Var.s, 1);
                        return;
                    case 2:
                        j15Var.c(j15Var.t, 2);
                        return;
                    case 3:
                        j15Var.c(j15Var.u, 3);
                        return;
                    case 4:
                        j15Var.c(j15Var.v, 4);
                        return;
                    case 5:
                        ayb aybVar2 = j15Var.d;
                        FrameLayout frameLayout22 = j15Var.g;
                        im9 im9Var4 = j15Var.b;
                        if (!j15Var.m.hasFocus()) {
                            t06 K2 = t06.K(im9Var4, frameLayout22);
                            K2.b(2131231659, ii6.M0(2131749677, null), new a15(j15Var, (byte) 2), false);
                            K2.b(2131232508, ii6.M0(2131749678, null), new a15(j15Var, (byte) 3), false);
                            v45 v45Var = j15Var.I;
                            if (v45Var == null) {
                                v45Var = new v45(j15Var.c, new i15(s4e.l(aybVar2)), aybVar2, bm.M(6.0f));
                                j15Var.I = v45Var;
                            }
                            if (!v45Var.d(frameLayout22, j15Var.j, im9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        j15Var.j();
                        j15Var.g();
                        bm.w1(j15Var.m);
                        j15Var.f.a.d0();
                        return;
                    default:
                        int length = j15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = j15Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.w1(editTextBoldCursor2);
                        j15Var.g();
                        return;
                }
            }
        });
        frameLayout2.addView(this.o, j3f.e(54, 40, 21));
        frameLayout2.setOnClickListener(new k(editTextBoldCursor, (byte) 1));
        f15Var.addView(frameLayout2, j3f.o(-1, 40));
        FrameLayout frameLayout3 = new FrameLayout(parentActivity);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(parentActivity);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        LinearLayout k = zu2.k(parentActivity, 0);
        this.r = e(parentActivity, 2131231958, ii6.M0(2131745781, null), false);
        this.s = e(parentActivity, 0, ii6.M0(2131749965, null), true);
        this.t = e(parentActivity, 0, ii6.M0(2131749961, null), true);
        this.u = e(parentActivity, 0, ii6.M0(2131749969, null), true);
        this.v = e(parentActivity, 0, ii6.M0(2131749957, null), true);
        ((LinearLayout) this.r.a).setOnClickListener(new View.OnClickListener(this) {
            public final j15 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                boolean z2 = false;
                byte b2 = 2;
                j15 j15Var = this.b;
                switch (b) {
                    case 0:
                        im9 im9Var2 = j15Var.b;
                        lva simpleMenuOverlay = im9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) j15Var.r.a).isAttachedToWindow()) {
                            t06 K = t06.K(im9Var2, (LinearLayout) j15Var.r.a);
                            final im9 im9Var3 = j15Var.f.a;
                            yl9 yl9Var = im9Var3.d;
                            xl9 xl9Var = yl9Var.q;
                            xl9[] xl9VarArr = {xl9.d, xl9.b, xl9.c, xl9.e};
                            int[] iArr = {2131749670, 2131749668, 2131749667, 2131749669};
                            int i = 0;
                            while (i < 4) {
                                xl9 xl9Var2 = xl9VarArr[i];
                                if (xl9Var == xl9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new ek9(im9Var3, xl9Var2, (byte) 8), ii6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((yl9Var.f() ? 1 : 0) + (yl9Var.g() ? 1 : 0) + (yl9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final va8 va8Var = new va8(im9Var3, K, c8VarArr, (byte) 28);
                                if (yl9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749368, null), yl9Var.t);
                                    c8VarArr[b4] = K.B();
                                }
                                if (yl9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749370, null), yl9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (yl9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749367, null), yl9Var.u);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                z41 z41Var = j15Var.H;
                                if (z41Var == null) {
                                    z41Var = new z41(j15Var, (LinearLayout) j15Var.r.a, simpleMenuOverlay);
                                    j15Var.H = z41Var;
                                }
                                K.p = new ky0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(z41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        j15Var.c(j15Var.s, 1);
                        return;
                    case 2:
                        j15Var.c(j15Var.t, 2);
                        return;
                    case 3:
                        j15Var.c(j15Var.u, 3);
                        return;
                    case 4:
                        j15Var.c(j15Var.v, 4);
                        return;
                    case 5:
                        ayb aybVar2 = j15Var.d;
                        FrameLayout frameLayout22 = j15Var.g;
                        im9 im9Var4 = j15Var.b;
                        if (!j15Var.m.hasFocus()) {
                            t06 K2 = t06.K(im9Var4, frameLayout22);
                            K2.b(2131231659, ii6.M0(2131749677, null), new a15(j15Var, (byte) 2), false);
                            K2.b(2131232508, ii6.M0(2131749678, null), new a15(j15Var, (byte) 3), false);
                            v45 v45Var = j15Var.I;
                            if (v45Var == null) {
                                v45Var = new v45(j15Var.c, new i15(s4e.l(aybVar2)), aybVar2, bm.M(6.0f));
                                j15Var.I = v45Var;
                            }
                            if (!v45Var.d(frameLayout22, j15Var.j, im9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        j15Var.j();
                        j15Var.g();
                        bm.w1(j15Var.m);
                        j15Var.f.a.d0();
                        return;
                    default:
                        int length = j15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = j15Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.w1(editTextBoldCursor2);
                        j15Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.s.a).setOnClickListener(new View.OnClickListener(this) {
            public final j15 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                boolean z2 = false;
                byte b2 = 2;
                j15 j15Var = this.b;
                switch (b) {
                    case 0:
                        im9 im9Var2 = j15Var.b;
                        lva simpleMenuOverlay = im9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) j15Var.r.a).isAttachedToWindow()) {
                            t06 K = t06.K(im9Var2, (LinearLayout) j15Var.r.a);
                            final im9 im9Var3 = j15Var.f.a;
                            yl9 yl9Var = im9Var3.d;
                            xl9 xl9Var = yl9Var.q;
                            xl9[] xl9VarArr = {xl9.d, xl9.b, xl9.c, xl9.e};
                            int[] iArr = {2131749670, 2131749668, 2131749667, 2131749669};
                            int i = 0;
                            while (i < 4) {
                                xl9 xl9Var2 = xl9VarArr[i];
                                if (xl9Var == xl9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new ek9(im9Var3, xl9Var2, (byte) 8), ii6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((yl9Var.f() ? 1 : 0) + (yl9Var.g() ? 1 : 0) + (yl9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final va8 va8Var = new va8(im9Var3, K, c8VarArr, (byte) 28);
                                if (yl9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749368, null), yl9Var.t);
                                    c8VarArr[b4] = K.B();
                                }
                                if (yl9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749370, null), yl9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (yl9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749367, null), yl9Var.u);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                z41 z41Var = j15Var.H;
                                if (z41Var == null) {
                                    z41Var = new z41(j15Var, (LinearLayout) j15Var.r.a, simpleMenuOverlay);
                                    j15Var.H = z41Var;
                                }
                                K.p = new ky0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(z41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        j15Var.c(j15Var.s, 1);
                        return;
                    case 2:
                        j15Var.c(j15Var.t, 2);
                        return;
                    case 3:
                        j15Var.c(j15Var.u, 3);
                        return;
                    case 4:
                        j15Var.c(j15Var.v, 4);
                        return;
                    case 5:
                        ayb aybVar2 = j15Var.d;
                        FrameLayout frameLayout22 = j15Var.g;
                        im9 im9Var4 = j15Var.b;
                        if (!j15Var.m.hasFocus()) {
                            t06 K2 = t06.K(im9Var4, frameLayout22);
                            K2.b(2131231659, ii6.M0(2131749677, null), new a15(j15Var, (byte) 2), false);
                            K2.b(2131232508, ii6.M0(2131749678, null), new a15(j15Var, (byte) 3), false);
                            v45 v45Var = j15Var.I;
                            if (v45Var == null) {
                                v45Var = new v45(j15Var.c, new i15(s4e.l(aybVar2)), aybVar2, bm.M(6.0f));
                                j15Var.I = v45Var;
                            }
                            if (!v45Var.d(frameLayout22, j15Var.j, im9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        j15Var.j();
                        j15Var.g();
                        bm.w1(j15Var.m);
                        j15Var.f.a.d0();
                        return;
                    default:
                        int length = j15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = j15Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.w1(editTextBoldCursor2);
                        j15Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.t.a).setOnClickListener(new View.OnClickListener(this) {
            public final j15 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                boolean z2 = false;
                byte b2 = 2;
                j15 j15Var = this.b;
                switch (b) {
                    case 0:
                        im9 im9Var2 = j15Var.b;
                        lva simpleMenuOverlay = im9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) j15Var.r.a).isAttachedToWindow()) {
                            t06 K = t06.K(im9Var2, (LinearLayout) j15Var.r.a);
                            final im9 im9Var3 = j15Var.f.a;
                            yl9 yl9Var = im9Var3.d;
                            xl9 xl9Var = yl9Var.q;
                            xl9[] xl9VarArr = {xl9.d, xl9.b, xl9.c, xl9.e};
                            int[] iArr = {2131749670, 2131749668, 2131749667, 2131749669};
                            int i = 0;
                            while (i < 4) {
                                xl9 xl9Var2 = xl9VarArr[i];
                                if (xl9Var == xl9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new ek9(im9Var3, xl9Var2, (byte) 8), ii6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((yl9Var.f() ? 1 : 0) + (yl9Var.g() ? 1 : 0) + (yl9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final va8 va8Var = new va8(im9Var3, K, c8VarArr, (byte) 28);
                                if (yl9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749368, null), yl9Var.t);
                                    c8VarArr[b4] = K.B();
                                }
                                if (yl9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749370, null), yl9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (yl9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749367, null), yl9Var.u);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                z41 z41Var = j15Var.H;
                                if (z41Var == null) {
                                    z41Var = new z41(j15Var, (LinearLayout) j15Var.r.a, simpleMenuOverlay);
                                    j15Var.H = z41Var;
                                }
                                K.p = new ky0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(z41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        j15Var.c(j15Var.s, 1);
                        return;
                    case 2:
                        j15Var.c(j15Var.t, 2);
                        return;
                    case 3:
                        j15Var.c(j15Var.u, 3);
                        return;
                    case 4:
                        j15Var.c(j15Var.v, 4);
                        return;
                    case 5:
                        ayb aybVar2 = j15Var.d;
                        FrameLayout frameLayout22 = j15Var.g;
                        im9 im9Var4 = j15Var.b;
                        if (!j15Var.m.hasFocus()) {
                            t06 K2 = t06.K(im9Var4, frameLayout22);
                            K2.b(2131231659, ii6.M0(2131749677, null), new a15(j15Var, (byte) 2), false);
                            K2.b(2131232508, ii6.M0(2131749678, null), new a15(j15Var, (byte) 3), false);
                            v45 v45Var = j15Var.I;
                            if (v45Var == null) {
                                v45Var = new v45(j15Var.c, new i15(s4e.l(aybVar2)), aybVar2, bm.M(6.0f));
                                j15Var.I = v45Var;
                            }
                            if (!v45Var.d(frameLayout22, j15Var.j, im9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        j15Var.j();
                        j15Var.g();
                        bm.w1(j15Var.m);
                        j15Var.f.a.d0();
                        return;
                    default:
                        int length = j15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = j15Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.w1(editTextBoldCursor2);
                        j15Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.u.a).setOnClickListener(new View.OnClickListener(this) {
            public final j15 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                boolean z2 = false;
                byte b2 = 2;
                j15 j15Var = this.b;
                switch (b) {
                    case 0:
                        im9 im9Var2 = j15Var.b;
                        lva simpleMenuOverlay = im9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) j15Var.r.a).isAttachedToWindow()) {
                            t06 K = t06.K(im9Var2, (LinearLayout) j15Var.r.a);
                            final im9 im9Var3 = j15Var.f.a;
                            yl9 yl9Var = im9Var3.d;
                            xl9 xl9Var = yl9Var.q;
                            xl9[] xl9VarArr = {xl9.d, xl9.b, xl9.c, xl9.e};
                            int[] iArr = {2131749670, 2131749668, 2131749667, 2131749669};
                            int i = 0;
                            while (i < 4) {
                                xl9 xl9Var2 = xl9VarArr[i];
                                if (xl9Var == xl9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new ek9(im9Var3, xl9Var2, (byte) 8), ii6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((yl9Var.f() ? 1 : 0) + (yl9Var.g() ? 1 : 0) + (yl9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final va8 va8Var = new va8(im9Var3, K, c8VarArr, (byte) 28);
                                if (yl9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749368, null), yl9Var.t);
                                    c8VarArr[b4] = K.B();
                                }
                                if (yl9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749370, null), yl9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (yl9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749367, null), yl9Var.u);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                z41 z41Var = j15Var.H;
                                if (z41Var == null) {
                                    z41Var = new z41(j15Var, (LinearLayout) j15Var.r.a, simpleMenuOverlay);
                                    j15Var.H = z41Var;
                                }
                                K.p = new ky0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(z41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        j15Var.c(j15Var.s, 1);
                        return;
                    case 2:
                        j15Var.c(j15Var.t, 2);
                        return;
                    case 3:
                        j15Var.c(j15Var.u, 3);
                        return;
                    case 4:
                        j15Var.c(j15Var.v, 4);
                        return;
                    case 5:
                        ayb aybVar2 = j15Var.d;
                        FrameLayout frameLayout22 = j15Var.g;
                        im9 im9Var4 = j15Var.b;
                        if (!j15Var.m.hasFocus()) {
                            t06 K2 = t06.K(im9Var4, frameLayout22);
                            K2.b(2131231659, ii6.M0(2131749677, null), new a15(j15Var, (byte) 2), false);
                            K2.b(2131232508, ii6.M0(2131749678, null), new a15(j15Var, (byte) 3), false);
                            v45 v45Var = j15Var.I;
                            if (v45Var == null) {
                                v45Var = new v45(j15Var.c, new i15(s4e.l(aybVar2)), aybVar2, bm.M(6.0f));
                                j15Var.I = v45Var;
                            }
                            if (!v45Var.d(frameLayout22, j15Var.j, im9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        j15Var.j();
                        j15Var.g();
                        bm.w1(j15Var.m);
                        j15Var.f.a.d0();
                        return;
                    default:
                        int length = j15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = j15Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.w1(editTextBoldCursor2);
                        j15Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.v.a).setOnClickListener(new View.OnClickListener(this) {
            public final j15 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                boolean z2 = false;
                byte b2 = 2;
                j15 j15Var = this.b;
                switch (b) {
                    case 0:
                        im9 im9Var2 = j15Var.b;
                        lva simpleMenuOverlay = im9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) j15Var.r.a).isAttachedToWindow()) {
                            t06 K = t06.K(im9Var2, (LinearLayout) j15Var.r.a);
                            final im9 im9Var3 = j15Var.f.a;
                            yl9 yl9Var = im9Var3.d;
                            xl9 xl9Var = yl9Var.q;
                            xl9[] xl9VarArr = {xl9.d, xl9.b, xl9.c, xl9.e};
                            int[] iArr = {2131749670, 2131749668, 2131749667, 2131749669};
                            int i = 0;
                            while (i < 4) {
                                xl9 xl9Var2 = xl9VarArr[i];
                                if (xl9Var == xl9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new ek9(im9Var3, xl9Var2, (byte) 8), ii6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((yl9Var.f() ? 1 : 0) + (yl9Var.g() ? 1 : 0) + (yl9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final va8 va8Var = new va8(im9Var3, K, c8VarArr, (byte) 28);
                                if (yl9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749368, null), yl9Var.t);
                                    c8VarArr[b4] = K.B();
                                }
                                if (yl9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749370, null), yl9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (yl9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            va8 va8Var2 = va8Var;
                                            im9 im9Var4 = im9Var3;
                                            switch (b5) {
                                                case 0:
                                                    yl9 yl9Var2 = im9Var4.d;
                                                    yl9Var2.u(yl9Var2.s, !yl9Var2.t, yl9Var2.u);
                                                    va8Var2.run();
                                                    return;
                                                case 1:
                                                    yl9 yl9Var3 = im9Var4.d;
                                                    yl9Var3.u(!yl9Var3.s, yl9Var3.t, yl9Var3.u);
                                                    va8Var2.run();
                                                    return;
                                                default:
                                                    yl9 yl9Var4 = im9Var4.d;
                                                    yl9Var4.u(yl9Var4.s, yl9Var4.t, !yl9Var4.u);
                                                    va8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ii6.M0(2131749367, null), yl9Var.u);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                z41 z41Var = j15Var.H;
                                if (z41Var == null) {
                                    z41Var = new z41(j15Var, (LinearLayout) j15Var.r.a, simpleMenuOverlay);
                                    j15Var.H = z41Var;
                                }
                                K.p = new ky0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(z41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        j15Var.c(j15Var.s, 1);
                        return;
                    case 2:
                        j15Var.c(j15Var.t, 2);
                        return;
                    case 3:
                        j15Var.c(j15Var.u, 3);
                        return;
                    case 4:
                        j15Var.c(j15Var.v, 4);
                        return;
                    case 5:
                        ayb aybVar2 = j15Var.d;
                        FrameLayout frameLayout22 = j15Var.g;
                        im9 im9Var4 = j15Var.b;
                        if (!j15Var.m.hasFocus()) {
                            t06 K2 = t06.K(im9Var4, frameLayout22);
                            K2.b(2131231659, ii6.M0(2131749677, null), new a15(j15Var, (byte) 2), false);
                            K2.b(2131232508, ii6.M0(2131749678, null), new a15(j15Var, (byte) 3), false);
                            v45 v45Var = j15Var.I;
                            if (v45Var == null) {
                                v45Var = new v45(j15Var.c, new i15(s4e.l(aybVar2)), aybVar2, bm.M(6.0f));
                                j15Var.I = v45Var;
                            }
                            if (!v45Var.d(frameLayout22, j15Var.j, im9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        j15Var.j();
                        j15Var.g();
                        bm.w1(j15Var.m);
                        j15Var.f.a.d0();
                        return;
                    default:
                        int length = j15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = j15Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.w1(editTextBoldCursor2);
                        j15Var.g();
                        return;
                }
            }
        });
        k.addView((LinearLayout) this.r.a, j3f.o(-2, 28));
        k.addView((LinearLayout) this.s.a, j3f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        h15 h15Var = new h15(parentActivity, (LinearLayout) this.t.a);
        this.w = h15Var;
        k.addView(h15Var, j3f.o(-2, 28));
        k.addView((LinearLayout) this.u.a, j3f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        k.addView((LinearLayout) this.v.a, j3f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        horizontalScrollView.addView(k, new FrameLayout.LayoutParams(-2, -1));
        frameLayout3.addView(horizontalScrollView, j3f.c(28.0f, -1));
        horizontalScrollView.setHorizontalFadingEdgeEnabled(true);
        horizontalScrollView.setFadingEdgeLength(bm.M(32.0f));
        f15Var.addView(frameLayout3, j3f.k(0.0f, 4.0f, 6.0f, 0.0f, -1, 28));
        this.h = f15Var;
        this.x = new xl4(currentAccount);
        t15 t15Var = new t15(parentActivity, aybVar, pd3Var, tm0Var, ceil);
        this.i = t15Var;
        t15Var.setVisibility(8);
        Objects.requireNonNull(jl9Var);
        t15Var.x = new ll4(jl9Var, (byte) 17);
        a();
        k();
    }

    public static TextView b(Context context, int i) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(bm.o());
        textView.setIncludeFontPadding(false);
        textView.setSingleLine();
        textView.setGravity(21);
        Drawable mutate = context.getResources().getDrawable(i).mutate();
        mutate.setBounds(0, 0, bm.M(13.0f), bm.M(13.0f));
        textView.setCompoundDrawables(mutate, null, null, null);
        textView.setCompoundDrawablePadding(bm.M(2.0f));
        return textView;
    }

    public static String d(String str, int i, String str2, String str3) {
        if (i <= 0) {
            return str;
        }
        if (i == 1 && str2 != null) {
            return str2;
        }
        return ii6.G(i, str3, new Object[0]);
    }

    public static q9d e(Context context, int i, String str, boolean z) {
        float f;
        float f2;
        ?? obj = new Object();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        if (i != 0) {
            f = 9.0f;
        } else {
            f = 11.0f;
        }
        int M = bm.M(f);
        if (z) {
            f2 = 5.0f;
        } else {
            f2 = 10.0f;
        }
        linearLayout.setPadding(M, 0, bm.M(f2), 0);
        if (i != 0) {
            ImageView k = jo4.k(context, i);
            k.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(k, j3f.t(16, 16, 16, 0, 0, 6, 0));
            obj.b = k;
        }
        r15 r15Var = new r15(context);
        obj.c = r15Var;
        r15Var.setTextSize(1, 14.0f);
        r15Var.setTypeface(bm.o());
        r15Var.setText(str);
        linearLayout.addView(r15Var, j3f.r(-2, -2, 16));
        if (z) {
            ImageView imageView = new ImageView(context);
            g15 g15Var = new g15();
            obj.d = g15Var;
            imageView.setImageDrawable(g15Var);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(imageView, j3f.t(18, 18, 16, 0, 0, 0, 0));
        }
        obj.a = linearLayout;
        t9f.b(linearLayout, 0.03f, 1.2f);
        return obj;
    }

    public final void a() {
        int i = eyb.A6;
        ayb aybVar = this.d;
        int u0 = eyb.u0(i, aybVar);
        int u02 = eyb.u0(eyb.s6, aybVar);
        TextView textView = this.k;
        if (textView != null) {
            textView.setTextColor(u0);
        }
        TextView textView2 = this.l;
        if (textView2 != null) {
            textView2.setTextColor(u0);
        }
        ImageView imageView = this.p;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        EditTextBoldCursor editTextBoldCursor = this.m;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.setTextColor(u0);
            editTextBoldCursor.setHintTextColor(u02);
            editTextBoldCursor.setCursorColor(eyb.u0(eyb.xi, aybVar));
        }
        TextView textView3 = this.n;
        if (textView3 != null) {
            textView3.setTextColor(u0);
            textView3.setBackground(new LayerDrawable(new Drawable[]{eyb.Y(bm.M(12.0f), eyb.p1(0.06f, u0)), eyb.V(eyb.p1(0.1f, u0), bm.M(12.0f), bm.M(12.0f))}));
        }
        ImageView imageView2 = this.o;
        if (imageView2 != null) {
            this.q = u02;
            imageView2.setBackground(new InsetDrawable((Drawable) eyb.c0(eyb.p1(0.1f, u0), 1, -1), bm.M(18.66f), 0, bm.M(6.0f), 0));
            imageView2.invalidate();
        }
        q9d[] q9dVarArr = {this.r, this.s, this.t, this.u, this.v};
        int i2 = 0;
        for (int i3 = 5; i2 < i3; i3 = 5) {
            q9d q9dVar = q9dVarArr[i2];
            if (q9dVar != null) {
                ((LinearLayout) q9dVar.a).setBackground(new LayerDrawable(new Drawable[]{eyb.Y(bm.M(14.0f), eyb.p1(0.06f, u0)), eyb.V(eyb.p1(0.1f, u0), bm.M(14.0f), bm.M(14.0f))}));
                ImageView imageView3 = (ImageView) q9dVar.b;
                if (imageView3 != null) {
                    imageView3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ((r15) q9dVar.c).setTextColor(u0);
                g15 g15Var = (g15) q9dVar.d;
                if (g15Var != null) {
                    Paint paint = g15Var.a;
                    if (paint.getColor() != u0) {
                        paint.setColor(u0);
                        g15Var.invalidateSelf();
                    }
                }
            }
            i2++;
        }
        t15 t15Var = this.i;
        if (t15Var != null) {
            s15 s15Var = t15Var.n;
            int i4 = eyb.A6;
            ayb aybVar2 = t15Var.d;
            t15Var.e = eyb.u0(i4, aybVar2);
            int u03 = eyb.u0(eyb.s6, aybVar2);
            t15Var.f = u03;
            t15Var.h.setTextColor(u03);
            for (int i5 = 0; i5 < s15Var.getChildCount(); i5++) {
                View childAt = s15Var.getChildAt(i5);
                if (childAt instanceof ViewGroup) {
                    childAt.setBackground(t15Var.b());
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                        if (viewGroup.getChildAt(i6) instanceof TextView) {
                            ((TextView) viewGroup.getChildAt(i6)).setTextColor(t15Var.e);
                        }
                    }
                }
            }
        }
    }

    public final void c(q9d q9dVar, int i) {
        if (this.b.getParentActivity() == null) {
            return;
        }
        this.G = q9dVar;
        im9 im9Var = this.f.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        im9Var.q0(3);
                    }
                } else {
                    im9Var.q0(2);
                }
            } else {
                im9Var.t0();
            }
        } else {
            im9Var.r0();
        }
        this.G = null;
    }

    public final void f() {
        String trim;
        bm.r(this.J);
        String str = this.y;
        if (str == null) {
            trim = "";
        } else {
            trim = str.trim();
        }
        im9 im9Var = this.f.a;
        im9Var.M = null;
        im9Var.O = null;
        im9Var.d.v(trim);
        im9Var.B0();
    }

    public final void g() {
        View fragmentView = this.b.getFragmentView();
        if (fragmentView != null) {
            fragmentView.setFocusableInTouchMode(true);
            fragmentView.requestFocus();
        }
        this.m.clearFocus();
    }

    public final TL_stars.StarGift h(String str) {
        String str2;
        String trim = str.trim();
        int i = 0;
        ArrayList arrayList = e7b.v(this.e, false).H;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if (starGift != null && starGift.availability_resale > 0 && (str2 = starGift.title) != null && str2.trim().equalsIgnoreCase(trim)) {
                return starGift;
            }
        }
        return null;
    }

    public final void i(String str) {
        if (str != null) {
            String trim = str.trim();
            if (!trim.isEmpty() && !trim.equalsIgnoreCase(this.z)) {
                this.z = trim;
                TL_stars.StarGift h = h(trim);
                xl4 xl4Var = this.x;
                if (h != null) {
                    xl4Var.y(h.title);
                    xl4Var.q(h.id);
                    return;
                }
                xl4Var.getClass();
                String replace = trim.trim().replace('\n', ' ');
                if (!replace.isEmpty()) {
                    ArrayList x = xl4Var.x();
                    for (int size = x.size() - 1; size >= 0; size--) {
                        if (((String) x.get(size)).equalsIgnoreCase(replace)) {
                            x.remove(size);
                        }
                    }
                    x.add(0, replace);
                    while (x.size() > 10) {
                        jo4.v(1, x);
                    }
                    ((SharedPreferences) xl4Var.b).edit().putString("market_search_recent", TextUtils.join("\n", x)).apply();
                }
            }
        }
    }

    public final void j() {
        a15 a15Var = this.J;
        bm.r(a15Var);
        this.y = "";
        EditTextBoldCursor editTextBoldCursor = this.m;
        if (!editTextBoldCursor.getText().toString().equals(this.y)) {
            editTextBoldCursor.setText(this.y);
            bm.r(a15Var);
        }
    }

    public final void k() {
        String str;
        int i = this.e;
        e7b v = e7b.v(i, false);
        e7b v2 = e7b.v(i, true);
        if (!v.e) {
            str = "…";
        } else {
            str = ii6.E(v.m().amount, ',');
        }
        this.k.setText(str);
        boolean z = v2.e;
        TextView textView = this.l;
        if (z) {
            textView.setText(v2.p().o(2).d());
        } else {
            textView.setText("…");
        }
    }

    public final void l() {
        boolean z;
        if (!this.m.hasFocus() && (this.D || this.m.getText().toString().trim().length() > 0)) {
            z = true;
        } else {
            z = false;
        }
        if (this.C == z) {
            return;
        }
        this.C = z;
        this.n.animate().cancel();
        TextView textView = this.n;
        if (z) {
            textView.setVisibility(0);
            this.n.setAlpha(0.0f);
            this.n.setScaleX(0.7f);
            this.n.setScaleY(0.7f);
            this.n.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(f73.h).withEndAction(null).start();
            return;
        }
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(200L).setInterpolator(f73.h).withEndAction(new a15(this, (byte) 0)).start();
    }

    public final void m() {
        t15 t15Var;
        byte b;
        t15 t15Var2;
        HashMap hashMap;
        LinearLayout a;
        mf0 mf0Var;
        String lowerCase;
        TL_stars.StarGift starGift;
        EditTextBoldCursor editTextBoldCursor = this.m;
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean z = false;
        t15 t15Var3 = this.i;
        if (hasFocus) {
            boolean z2 = this.A;
            String obj = editTextBoldCursor.getText().toString();
            ArrayList arrayList = new ArrayList();
            xl4 xl4Var = this.x;
            xl4Var.getClass();
            ArrayList arrayList2 = new ArrayList(xl4Var.r().entrySet());
            Collections.sort(arrayList2, new v23((byte) 23));
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            b = 1;
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                arrayList3.add((Long) ((Map.Entry) obj2).getKey());
            }
            int size2 = arrayList3.size();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 < size2) {
                    Object obj3 = arrayList3.get(i3);
                    i3++;
                    long longValue = ((Long) obj3).longValue();
                    ?? r15 = e7b.v(this.e, z).H;
                    int size3 = r15.size();
                    int i4 = z;
                    while (true) {
                        if (i4 < size3) {
                            Object obj4 = r15.get(i4);
                            int i5 = i4 + 1;
                            starGift = (TL_stars.StarGift) obj4;
                            t15Var2 = t15Var3;
                            if (starGift != null && starGift.id == longValue) {
                                break;
                            }
                            t15Var3 = t15Var2;
                            i4 = i5;
                        } else {
                            t15Var2 = t15Var3;
                            starGift = null;
                            break;
                        }
                    }
                    if (starGift != null) {
                        i2++;
                        if (i2 > 3) {
                            break;
                        } else if (zye.b(starGift.title, obj)) {
                            ?? obj5 = new Object();
                            obj5.a = starGift.id;
                            obj5.b = starGift.title;
                            obj5.c = starGift.getDocument();
                            arrayList.add(obj5);
                        }
                    }
                    t15Var3 = t15Var2;
                    z = false;
                } else {
                    t15Var2 = t15Var3;
                    break;
                }
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList x = xl4Var.x();
            int size4 = x.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj6 = x.get(i6);
                i6++;
                String str = (String) obj6;
                if (h(str) == null && zye.b(str, obj)) {
                    arrayList4.add(str);
                }
            }
            t15Var = t15Var2;
            ?? r1 = t15Var.n;
            ArrayList arrayList5 = new ArrayList();
            HashMap hashMap2 = new HashMap();
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj7 = arrayList.get(i7);
                i7++;
                q15 q15Var = (q15) obj7;
                if (arrayList5.size() >= 10) {
                    break;
                }
                String str2 = "c" + q15Var.a;
                arrayList5.add(str2);
                hashMap2.put(str2, q15Var);
            }
            int size6 = arrayList4.size();
            int i8 = 0;
            while (i8 < size6) {
                Object obj8 = arrayList4.get(i8);
                i8++;
                String str3 = (String) obj8;
                if (arrayList5.size() >= 10) {
                    break;
                }
                StringBuilder sb = new StringBuilder("q");
                if (str3 == null) {
                    lowerCase = "";
                } else {
                    lowerCase = str3.toLowerCase(Locale.ROOT);
                }
                sb.append(lowerCase);
                String sb2 = sb.toString();
                if (!hashMap2.containsKey(sb2)) {
                    arrayList5.add(sb2);
                    hashMap2.put(sb2, str3);
                }
            }
            HashMap hashMap3 = new HashMap();
            for (int i9 = 0; i9 < r1.getChildCount(); i9++) {
                hashMap3.put((String) r1.getChildAt(i9).getTag(), r1.getChildAt(i9));
            }
            for (Map.Entry entry : hashMap3.entrySet()) {
                if (!hashMap2.containsKey(entry.getKey())) {
                    View view = (View) entry.getValue();
                    ((HashMap) r1.c).remove(view);
                    if (z2 && view.getWidth() > 0) {
                        view.animate().cancel();
                        int left = view.getLeft();
                        int top = view.getTop();
                        r1.removeView(view);
                        r1.getOverlay().add(view);
                        view.layout(left, top, view.getMeasuredWidth() + left, view.getMeasuredHeight() + top);
                        view.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setStartDelay(0L).setDuration(140L).setInterpolator(f73.i).withEndAction(new si4(r1, view, (byte) 13)).start();
                    } else {
                        r1.removeView(view);
                    }
                }
            }
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String str4 = (String) arrayList5.get(i10);
                View view2 = (View) hashMap3.get(str4);
                if (view2 == null) {
                    Object obj9 = hashMap2.get(str4);
                    if (obj9 instanceof q15) {
                        q15 q15Var2 = (q15) obj9;
                        a = t15Var.a();
                        a.setPadding(bm.M(5.0f), 0, bm.M(12.0f), 0);
                        mf0 mf0Var2 = new mf0(t15Var.getContext());
                        mf0Var2.getImageReceiver().M(0);
                        TLRPC.Document document = q15Var2.c;
                        if (document != null) {
                            hashMap = hashMap3;
                            mf0Var2.k(tt5.b(document), "20_20_firstframe", tt5.c(xf4.x(document.thumbs, bm.M(20.0f), false, null, false), document), "20_20", ls3.f(document, eyb.U6, 0.3f, null), document);
                            mf0Var = mf0Var2;
                        } else {
                            hashMap = hashMap3;
                            mf0Var = mf0Var2;
                        }
                        a.addView(mf0Var, j3f.t(20, 20, 16, 0, 0, 5, 0));
                        a.addView(t15Var.c(q15Var2.b), j3f.r(-2, -2, 16));
                        a.setOnClickListener(new eh3(t15Var, q15Var2, (byte) 22));
                        a.setOnLongClickListener(new v0(t15Var, q15Var2, (byte) 3));
                        a.setContentDescription(q15Var2.b);
                    } else {
                        hashMap = hashMap3;
                        String str5 = (String) obj9;
                        a = t15Var.a();
                        a.addView(t15Var.c(str5), j3f.r(-2, -2, 16));
                        a.setOnClickListener(new eh3(t15Var, str5, (byte) 21));
                        a.setOnLongClickListener(new v0(t15Var, str5, (byte) 2));
                        a.setContentDescription(str5);
                    }
                    a.setTag(str4);
                    r1.addView(a, Math.min(i10, r1.getChildCount()));
                    if (z2) {
                        a.setAlpha(0.0f);
                        a.setScaleX(0.7f);
                        a.setScaleY(0.7f);
                        a.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(60L).setDuration(220L).setInterpolator((f73) r1.d).start();
                    }
                } else {
                    hashMap = hashMap3;
                    if (r1.indexOfChild(view2) != i10) {
                        r1.removeView(view2);
                        r1.addView(view2, i10);
                    }
                }
                i10++;
                hashMap3 = hashMap;
            }
            r1.b = z2;
            t15Var.r = z2;
            hasFocus = !arrayList5.isEmpty();
        } else {
            t15Var = t15Var3;
            b = 1;
        }
        if (hasFocus == this.A) {
            return;
        }
        this.A = hasFocus;
        t15Var.animate().cancel();
        if (hasFocus) {
            this.f.a.z0();
            t15Var.setVisibility(0);
            t15Var.setAlpha(0.0f);
            t15Var.setPivotY(0.0f);
            t15Var.setPivotX(t15Var.getWidth() / 2.0f);
            t15Var.setScaleX(0.96f);
            t15Var.setScaleY(0.96f);
            t15Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(f73.h).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final j15 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b2 = r2;
                    j15 j15Var = this.b;
                    switch (b2) {
                        case 0:
                            j15Var.f.a.z0();
                            return;
                        default:
                            j15Var.f.a.z0();
                            return;
                    }
                }
            }).withEndAction(null).start();
            return;
        }
        final byte b2 = b;
        t15Var.animate().alpha(0.0f).scaleX(0.97f).scaleY(0.97f).setDuration(150L).setInterpolator(f73.g).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final j15 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b22 = b2;
                j15 j15Var = this.b;
                switch (b22) {
                    case 0:
                        j15Var.f.a.z0();
                        return;
                    default:
                        j15Var.f.a.z0();
                        return;
                }
            }
        }).withEndAction(new a15(this, (byte) 4)).start();
    }
}
