package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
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
public final class q05 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public ValueAnimator F;
    public t7d G;
    public z41 H;
    public h45 I;
    public final int a;
    public final jl9 b;
    public final nh0 c;
    public final iwb d;
    public final int e;
    public final lk9 f;
    public final FrameLayout g;
    public final m05 h;
    public final b15 i;
    public final LinearLayout j;
    public final TextView k;
    public final TextView l;
    public final EditTextBoldCursor m;
    public final TextView n;
    public final ImageView o;
    public final ImageView p;
    public int q;
    public final t7d r;
    public final t7d s;
    public final t7d t;
    public final t7d u;
    public final t7d v;
    public final o05 w;
    public final a15 x;
    public String z;
    public String y = "";
    public boolean E = true;
    public final i05 J = new i05(this, (byte) 5);

    public q05(jl9 jl9Var, nh0 nh0Var, iwb iwbVar, lk9 lk9Var) {
        tm4 tm4Var = new tm4(this, (byte) 4);
        this.b = jl9Var;
        this.c = nh0Var;
        this.d = iwbVar;
        int currentAccount = jl9Var.getCurrentAccount();
        this.e = currentAccount;
        this.f = lk9Var;
        Activity parentActivity = jl9Var.getParentActivity();
        wm0 l = v2e.l(iwbVar);
        int ceil = (int) Math.ceil(Math.abs(l.r) + (l.n * 3.5f));
        this.a = ceil;
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        int M = bm.M(6.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setMinimumWidth(bm.M(58.0f));
        qm0 c = nh0Var.d.c(frameLayout, v2e.l(iwbVar), false);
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
        linearLayout.addView(this.k, k1f.r(-2, -2, 5));
        linearLayout.addView(this.l, k1f.t(-2, -2, 5, 0, 1, 0, 0));
        frameLayout.addView(linearLayout, k1f.c(-1.0f, -2));
        w7f.b(frameLayout, 0.04f, 1.5f);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final q05 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                q05 q05Var = this.b;
                switch (b) {
                    case 0:
                        q05Var.j();
                        q05Var.g();
                        bm.w1(q05Var.m);
                        q05Var.f.a.a0();
                        return;
                    case 1:
                        int length = q05Var.m.length();
                        EditTextBoldCursor editTextBoldCursor = q05Var.m;
                        if (length > 0) {
                            editTextBoldCursor.setText("");
                            return;
                        }
                        bm.w1(editTextBoldCursor);
                        q05Var.g();
                        return;
                    case 2:
                        jl9 jl9Var2 = q05Var.b;
                        gua simpleMenuOverlay = jl9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) q05Var.r.a).isAttachedToWindow()) {
                            wz5 K = wz5.K(jl9Var2, (LinearLayout) q05Var.r.a);
                            final jl9 jl9Var3 = q05Var.f.a;
                            al9 al9Var = jl9Var3.d;
                            zk9 zk9Var = al9Var.q;
                            zk9[] zk9VarArr = {zk9.c, zk9.d, zk9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                zk9 zk9Var2 = zk9VarArr[i2];
                                if (zk9Var == zk9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                int i3 = i;
                                K.h(new hj9(jl9Var3, zk9Var2, (byte) 7), kh6.M0(zk9Var2.b, null), z);
                                i2++;
                                i = i3;
                                b2 = b2;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b3 = b2;
                            if ((al9Var.f() ? 1 : 0) + (al9Var.g() ? 1 : 0) + (al9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final wd8 wd8Var = new wd8(jl9Var3, K, c8VarArr, (byte) 24);
                                if (al9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749385, null), al9Var.t);
                                    c8VarArr[b3] = K.B();
                                }
                                if (al9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749387, null), al9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (al9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749384, null), al9Var.u);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                z41 z41Var = q05Var.H;
                                if (z41Var == null) {
                                    z41Var = new z41(q05Var, (LinearLayout) q05Var.r.a, simpleMenuOverlay);
                                    q05Var.H = z41Var;
                                }
                                K.p = new ky0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(z41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 3:
                        q05Var.c(q05Var.s, 1);
                        return;
                    case 4:
                        q05Var.c(q05Var.t, 2);
                        return;
                    case 5:
                        q05Var.c(q05Var.u, 3);
                        return;
                    case 6:
                        q05Var.c(q05Var.v, 4);
                        return;
                    default:
                        iwb iwbVar2 = q05Var.d;
                        FrameLayout frameLayout2 = q05Var.g;
                        jl9 jl9Var4 = q05Var.b;
                        if (!q05Var.m.hasFocus()) {
                            wz5 K2 = wz5.K(jl9Var4, frameLayout2);
                            K2.b(2131231659, kh6.M0(2131749686, null), new i05(q05Var, (byte) 1), false);
                            K2.b(2131232508, kh6.M0(2131749687, null), new i05(q05Var, (byte) 2), false);
                            h45 h45Var = q05Var.I;
                            if (h45Var == null) {
                                h45Var = new h45(q05Var.c, new p05(v2e.l(iwbVar2)), iwbVar2, bm.M(6.0f));
                                q05Var.I = h45Var;
                            }
                            if (!h45Var.d(frameLayout2, q05Var.j, jl9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.g = frameLayout;
        m05 m05Var = new m05(this, parentActivity, ceil);
        sm0 sm0Var = nh0Var.c;
        qm0 c2 = sm0Var.c(m05Var, v2e.l(iwbVar), false);
        c2.s(bm.M(18.0f));
        c2.r(ceil);
        m05Var.setBackground(c2);
        m05Var.setOrientation(1);
        m05Var.setPadding(bm.M(7.0f) + ceil, bm.M(4.0f) + ceil, ceil, bm.M(7.0f) + ceil);
        m05Var.setClickable(true);
        FrameLayout frameLayout2 = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        this.p = imageView;
        imageView.setImageResource(2131232531);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        frameLayout2.addView(imageView, k1f.d(24, 24.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        this.m = editTextBoldCursor;
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setHint(kh6.M0(2131749684, null));
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new d7(this, (byte) 26));
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 11));
        editTextBoldCursor.setOnFocusChangeListener(new l05(this, editTextBoldCursor, (byte) 0));
        frameLayout2.addView(editTextBoldCursor, k1f.d(-1, -1.0f, 119, 37.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        this.n.setTypeface(bm.o());
        this.n.setGravity(17);
        this.n.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        this.n.setText(kh6.M0(2131752059, null));
        this.n.setVisibility(8);
        w7f.a(this.n);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final q05 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                q05 q05Var = this.b;
                switch (b) {
                    case 0:
                        q05Var.j();
                        q05Var.g();
                        bm.w1(q05Var.m);
                        q05Var.f.a.a0();
                        return;
                    case 1:
                        int length = q05Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q05Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.w1(editTextBoldCursor2);
                        q05Var.g();
                        return;
                    case 2:
                        jl9 jl9Var2 = q05Var.b;
                        gua simpleMenuOverlay = jl9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) q05Var.r.a).isAttachedToWindow()) {
                            wz5 K = wz5.K(jl9Var2, (LinearLayout) q05Var.r.a);
                            final jl9 jl9Var3 = q05Var.f.a;
                            al9 al9Var = jl9Var3.d;
                            zk9 zk9Var = al9Var.q;
                            zk9[] zk9VarArr = {zk9.c, zk9.d, zk9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                zk9 zk9Var2 = zk9VarArr[i2];
                                if (zk9Var == zk9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                int i3 = i;
                                K.h(new hj9(jl9Var3, zk9Var2, (byte) 7), kh6.M0(zk9Var2.b, null), z);
                                i2++;
                                i = i3;
                                b2 = b2;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b3 = b2;
                            if ((al9Var.f() ? 1 : 0) + (al9Var.g() ? 1 : 0) + (al9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final wd8 wd8Var = new wd8(jl9Var3, K, c8VarArr, (byte) 24);
                                if (al9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749385, null), al9Var.t);
                                    c8VarArr[b3] = K.B();
                                }
                                if (al9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749387, null), al9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (al9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749384, null), al9Var.u);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                z41 z41Var = q05Var.H;
                                if (z41Var == null) {
                                    z41Var = new z41(q05Var, (LinearLayout) q05Var.r.a, simpleMenuOverlay);
                                    q05Var.H = z41Var;
                                }
                                K.p = new ky0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(z41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 3:
                        q05Var.c(q05Var.s, 1);
                        return;
                    case 4:
                        q05Var.c(q05Var.t, 2);
                        return;
                    case 5:
                        q05Var.c(q05Var.u, 3);
                        return;
                    case 6:
                        q05Var.c(q05Var.v, 4);
                        return;
                    default:
                        iwb iwbVar2 = q05Var.d;
                        FrameLayout frameLayout22 = q05Var.g;
                        jl9 jl9Var4 = q05Var.b;
                        if (!q05Var.m.hasFocus()) {
                            wz5 K2 = wz5.K(jl9Var4, frameLayout22);
                            K2.b(2131231659, kh6.M0(2131749686, null), new i05(q05Var, (byte) 1), false);
                            K2.b(2131232508, kh6.M0(2131749687, null), new i05(q05Var, (byte) 2), false);
                            h45 h45Var = q05Var.I;
                            if (h45Var == null) {
                                h45Var = new h45(q05Var.c, new p05(v2e.l(iwbVar2)), iwbVar2, bm.M(6.0f));
                                q05Var.I = h45Var;
                            }
                            if (!h45Var.d(frameLayout22, q05Var.j, jl9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout2.addView(this.n, k1f.d(-2, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        ImageView imageView2 = new ImageView(parentActivity);
        this.o = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this);
        f7Var.f = bm.M(6.0f);
        this.o.setImageDrawable(f7Var);
        this.o.setPadding(bm.M(18.66f), 0, bm.M(6.0f), 0);
        this.o.setContentDescription(kh6.M0(2131752057, null));
        this.o.setVisibility(8);
        this.o.setOnClickListener(new View.OnClickListener(this) {
            public final q05 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                q05 q05Var = this.b;
                switch (b) {
                    case 0:
                        q05Var.j();
                        q05Var.g();
                        bm.w1(q05Var.m);
                        q05Var.f.a.a0();
                        return;
                    case 1:
                        int length = q05Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q05Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.w1(editTextBoldCursor2);
                        q05Var.g();
                        return;
                    case 2:
                        jl9 jl9Var2 = q05Var.b;
                        gua simpleMenuOverlay = jl9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) q05Var.r.a).isAttachedToWindow()) {
                            wz5 K = wz5.K(jl9Var2, (LinearLayout) q05Var.r.a);
                            final jl9 jl9Var3 = q05Var.f.a;
                            al9 al9Var = jl9Var3.d;
                            zk9 zk9Var = al9Var.q;
                            zk9[] zk9VarArr = {zk9.c, zk9.d, zk9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                zk9 zk9Var2 = zk9VarArr[i2];
                                if (zk9Var == zk9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                int i3 = i;
                                K.h(new hj9(jl9Var3, zk9Var2, (byte) 7), kh6.M0(zk9Var2.b, null), z);
                                i2++;
                                i = i3;
                                b2 = b2;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b3 = b2;
                            if ((al9Var.f() ? 1 : 0) + (al9Var.g() ? 1 : 0) + (al9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final wd8 wd8Var = new wd8(jl9Var3, K, c8VarArr, (byte) 24);
                                if (al9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749385, null), al9Var.t);
                                    c8VarArr[b3] = K.B();
                                }
                                if (al9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749387, null), al9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (al9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749384, null), al9Var.u);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                z41 z41Var = q05Var.H;
                                if (z41Var == null) {
                                    z41Var = new z41(q05Var, (LinearLayout) q05Var.r.a, simpleMenuOverlay);
                                    q05Var.H = z41Var;
                                }
                                K.p = new ky0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(z41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 3:
                        q05Var.c(q05Var.s, 1);
                        return;
                    case 4:
                        q05Var.c(q05Var.t, 2);
                        return;
                    case 5:
                        q05Var.c(q05Var.u, 3);
                        return;
                    case 6:
                        q05Var.c(q05Var.v, 4);
                        return;
                    default:
                        iwb iwbVar2 = q05Var.d;
                        FrameLayout frameLayout22 = q05Var.g;
                        jl9 jl9Var4 = q05Var.b;
                        if (!q05Var.m.hasFocus()) {
                            wz5 K2 = wz5.K(jl9Var4, frameLayout22);
                            K2.b(2131231659, kh6.M0(2131749686, null), new i05(q05Var, (byte) 1), false);
                            K2.b(2131232508, kh6.M0(2131749687, null), new i05(q05Var, (byte) 2), false);
                            h45 h45Var = q05Var.I;
                            if (h45Var == null) {
                                h45Var = new h45(q05Var.c, new p05(v2e.l(iwbVar2)), iwbVar2, bm.M(6.0f));
                                q05Var.I = h45Var;
                            }
                            if (!h45Var.d(frameLayout22, q05Var.j, jl9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout2.addView(this.o, k1f.e(54, 40, 21));
        frameLayout2.setOnClickListener(new k(editTextBoldCursor, (byte) 1));
        m05Var.addView(frameLayout2, k1f.o(-1, 40));
        FrameLayout frameLayout3 = new FrameLayout(parentActivity);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(parentActivity);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        LinearLayout l2 = lu2.l(parentActivity, 0);
        this.r = e(parentActivity, 2131231958, kh6.M0(2131745805, null), false);
        this.s = e(parentActivity, 0, kh6.M0(2131749968, null), true);
        this.t = e(parentActivity, 0, kh6.M0(2131749964, null), true);
        this.u = e(parentActivity, 0, kh6.M0(2131749972, null), true);
        this.v = e(parentActivity, 0, kh6.M0(2131749960, null), true);
        ((LinearLayout) this.r.a).setOnClickListener(new View.OnClickListener(this) {
            public final q05 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                q05 q05Var = this.b;
                switch (b) {
                    case 0:
                        q05Var.j();
                        q05Var.g();
                        bm.w1(q05Var.m);
                        q05Var.f.a.a0();
                        return;
                    case 1:
                        int length = q05Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q05Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.w1(editTextBoldCursor2);
                        q05Var.g();
                        return;
                    case 2:
                        jl9 jl9Var2 = q05Var.b;
                        gua simpleMenuOverlay = jl9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) q05Var.r.a).isAttachedToWindow()) {
                            wz5 K = wz5.K(jl9Var2, (LinearLayout) q05Var.r.a);
                            final jl9 jl9Var3 = q05Var.f.a;
                            al9 al9Var = jl9Var3.d;
                            zk9 zk9Var = al9Var.q;
                            zk9[] zk9VarArr = {zk9.c, zk9.d, zk9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                zk9 zk9Var2 = zk9VarArr[i2];
                                if (zk9Var == zk9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                int i3 = i;
                                K.h(new hj9(jl9Var3, zk9Var2, (byte) 7), kh6.M0(zk9Var2.b, null), z);
                                i2++;
                                i = i3;
                                b2 = b2;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b3 = b2;
                            if ((al9Var.f() ? 1 : 0) + (al9Var.g() ? 1 : 0) + (al9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final wd8 wd8Var = new wd8(jl9Var3, K, c8VarArr, (byte) 24);
                                if (al9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749385, null), al9Var.t);
                                    c8VarArr[b3] = K.B();
                                }
                                if (al9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749387, null), al9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (al9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749384, null), al9Var.u);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                z41 z41Var = q05Var.H;
                                if (z41Var == null) {
                                    z41Var = new z41(q05Var, (LinearLayout) q05Var.r.a, simpleMenuOverlay);
                                    q05Var.H = z41Var;
                                }
                                K.p = new ky0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(z41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 3:
                        q05Var.c(q05Var.s, 1);
                        return;
                    case 4:
                        q05Var.c(q05Var.t, 2);
                        return;
                    case 5:
                        q05Var.c(q05Var.u, 3);
                        return;
                    case 6:
                        q05Var.c(q05Var.v, 4);
                        return;
                    default:
                        iwb iwbVar2 = q05Var.d;
                        FrameLayout frameLayout22 = q05Var.g;
                        jl9 jl9Var4 = q05Var.b;
                        if (!q05Var.m.hasFocus()) {
                            wz5 K2 = wz5.K(jl9Var4, frameLayout22);
                            K2.b(2131231659, kh6.M0(2131749686, null), new i05(q05Var, (byte) 1), false);
                            K2.b(2131232508, kh6.M0(2131749687, null), new i05(q05Var, (byte) 2), false);
                            h45 h45Var = q05Var.I;
                            if (h45Var == null) {
                                h45Var = new h45(q05Var.c, new p05(v2e.l(iwbVar2)), iwbVar2, bm.M(6.0f));
                                q05Var.I = h45Var;
                            }
                            if (!h45Var.d(frameLayout22, q05Var.j, jl9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ((LinearLayout) this.s.a).setOnClickListener(new View.OnClickListener(this) {
            public final q05 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                q05 q05Var = this.b;
                switch (b) {
                    case 0:
                        q05Var.j();
                        q05Var.g();
                        bm.w1(q05Var.m);
                        q05Var.f.a.a0();
                        return;
                    case 1:
                        int length = q05Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q05Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.w1(editTextBoldCursor2);
                        q05Var.g();
                        return;
                    case 2:
                        jl9 jl9Var2 = q05Var.b;
                        gua simpleMenuOverlay = jl9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) q05Var.r.a).isAttachedToWindow()) {
                            wz5 K = wz5.K(jl9Var2, (LinearLayout) q05Var.r.a);
                            final jl9 jl9Var3 = q05Var.f.a;
                            al9 al9Var = jl9Var3.d;
                            zk9 zk9Var = al9Var.q;
                            zk9[] zk9VarArr = {zk9.c, zk9.d, zk9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                zk9 zk9Var2 = zk9VarArr[i2];
                                if (zk9Var == zk9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                int i3 = i;
                                K.h(new hj9(jl9Var3, zk9Var2, (byte) 7), kh6.M0(zk9Var2.b, null), z);
                                i2++;
                                i = i3;
                                b2 = b2;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b3 = b2;
                            if ((al9Var.f() ? 1 : 0) + (al9Var.g() ? 1 : 0) + (al9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final wd8 wd8Var = new wd8(jl9Var3, K, c8VarArr, (byte) 24);
                                if (al9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749385, null), al9Var.t);
                                    c8VarArr[b3] = K.B();
                                }
                                if (al9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749387, null), al9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (al9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749384, null), al9Var.u);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                z41 z41Var = q05Var.H;
                                if (z41Var == null) {
                                    z41Var = new z41(q05Var, (LinearLayout) q05Var.r.a, simpleMenuOverlay);
                                    q05Var.H = z41Var;
                                }
                                K.p = new ky0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(z41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 3:
                        q05Var.c(q05Var.s, 1);
                        return;
                    case 4:
                        q05Var.c(q05Var.t, 2);
                        return;
                    case 5:
                        q05Var.c(q05Var.u, 3);
                        return;
                    case 6:
                        q05Var.c(q05Var.v, 4);
                        return;
                    default:
                        iwb iwbVar2 = q05Var.d;
                        FrameLayout frameLayout22 = q05Var.g;
                        jl9 jl9Var4 = q05Var.b;
                        if (!q05Var.m.hasFocus()) {
                            wz5 K2 = wz5.K(jl9Var4, frameLayout22);
                            K2.b(2131231659, kh6.M0(2131749686, null), new i05(q05Var, (byte) 1), false);
                            K2.b(2131232508, kh6.M0(2131749687, null), new i05(q05Var, (byte) 2), false);
                            h45 h45Var = q05Var.I;
                            if (h45Var == null) {
                                h45Var = new h45(q05Var.c, new p05(v2e.l(iwbVar2)), iwbVar2, bm.M(6.0f));
                                q05Var.I = h45Var;
                            }
                            if (!h45Var.d(frameLayout22, q05Var.j, jl9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ((LinearLayout) this.t.a).setOnClickListener(new View.OnClickListener(this) {
            public final q05 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                q05 q05Var = this.b;
                switch (b) {
                    case 0:
                        q05Var.j();
                        q05Var.g();
                        bm.w1(q05Var.m);
                        q05Var.f.a.a0();
                        return;
                    case 1:
                        int length = q05Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q05Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.w1(editTextBoldCursor2);
                        q05Var.g();
                        return;
                    case 2:
                        jl9 jl9Var2 = q05Var.b;
                        gua simpleMenuOverlay = jl9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) q05Var.r.a).isAttachedToWindow()) {
                            wz5 K = wz5.K(jl9Var2, (LinearLayout) q05Var.r.a);
                            final jl9 jl9Var3 = q05Var.f.a;
                            al9 al9Var = jl9Var3.d;
                            zk9 zk9Var = al9Var.q;
                            zk9[] zk9VarArr = {zk9.c, zk9.d, zk9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                zk9 zk9Var2 = zk9VarArr[i2];
                                if (zk9Var == zk9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                int i3 = i;
                                K.h(new hj9(jl9Var3, zk9Var2, (byte) 7), kh6.M0(zk9Var2.b, null), z);
                                i2++;
                                i = i3;
                                b2 = b2;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b3 = b2;
                            if ((al9Var.f() ? 1 : 0) + (al9Var.g() ? 1 : 0) + (al9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final wd8 wd8Var = new wd8(jl9Var3, K, c8VarArr, (byte) 24);
                                if (al9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749385, null), al9Var.t);
                                    c8VarArr[b3] = K.B();
                                }
                                if (al9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749387, null), al9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (al9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749384, null), al9Var.u);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                z41 z41Var = q05Var.H;
                                if (z41Var == null) {
                                    z41Var = new z41(q05Var, (LinearLayout) q05Var.r.a, simpleMenuOverlay);
                                    q05Var.H = z41Var;
                                }
                                K.p = new ky0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(z41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 3:
                        q05Var.c(q05Var.s, 1);
                        return;
                    case 4:
                        q05Var.c(q05Var.t, 2);
                        return;
                    case 5:
                        q05Var.c(q05Var.u, 3);
                        return;
                    case 6:
                        q05Var.c(q05Var.v, 4);
                        return;
                    default:
                        iwb iwbVar2 = q05Var.d;
                        FrameLayout frameLayout22 = q05Var.g;
                        jl9 jl9Var4 = q05Var.b;
                        if (!q05Var.m.hasFocus()) {
                            wz5 K2 = wz5.K(jl9Var4, frameLayout22);
                            K2.b(2131231659, kh6.M0(2131749686, null), new i05(q05Var, (byte) 1), false);
                            K2.b(2131232508, kh6.M0(2131749687, null), new i05(q05Var, (byte) 2), false);
                            h45 h45Var = q05Var.I;
                            if (h45Var == null) {
                                h45Var = new h45(q05Var.c, new p05(v2e.l(iwbVar2)), iwbVar2, bm.M(6.0f));
                                q05Var.I = h45Var;
                            }
                            if (!h45Var.d(frameLayout22, q05Var.j, jl9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ((LinearLayout) this.u.a).setOnClickListener(new View.OnClickListener(this) {
            public final q05 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                q05 q05Var = this.b;
                switch (b) {
                    case 0:
                        q05Var.j();
                        q05Var.g();
                        bm.w1(q05Var.m);
                        q05Var.f.a.a0();
                        return;
                    case 1:
                        int length = q05Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q05Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.w1(editTextBoldCursor2);
                        q05Var.g();
                        return;
                    case 2:
                        jl9 jl9Var2 = q05Var.b;
                        gua simpleMenuOverlay = jl9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) q05Var.r.a).isAttachedToWindow()) {
                            wz5 K = wz5.K(jl9Var2, (LinearLayout) q05Var.r.a);
                            final jl9 jl9Var3 = q05Var.f.a;
                            al9 al9Var = jl9Var3.d;
                            zk9 zk9Var = al9Var.q;
                            zk9[] zk9VarArr = {zk9.c, zk9.d, zk9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                zk9 zk9Var2 = zk9VarArr[i2];
                                if (zk9Var == zk9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                int i3 = i;
                                K.h(new hj9(jl9Var3, zk9Var2, (byte) 7), kh6.M0(zk9Var2.b, null), z);
                                i2++;
                                i = i3;
                                b2 = b2;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b3 = b2;
                            if ((al9Var.f() ? 1 : 0) + (al9Var.g() ? 1 : 0) + (al9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final wd8 wd8Var = new wd8(jl9Var3, K, c8VarArr, (byte) 24);
                                if (al9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749385, null), al9Var.t);
                                    c8VarArr[b3] = K.B();
                                }
                                if (al9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749387, null), al9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (al9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749384, null), al9Var.u);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                z41 z41Var = q05Var.H;
                                if (z41Var == null) {
                                    z41Var = new z41(q05Var, (LinearLayout) q05Var.r.a, simpleMenuOverlay);
                                    q05Var.H = z41Var;
                                }
                                K.p = new ky0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(z41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 3:
                        q05Var.c(q05Var.s, 1);
                        return;
                    case 4:
                        q05Var.c(q05Var.t, 2);
                        return;
                    case 5:
                        q05Var.c(q05Var.u, 3);
                        return;
                    case 6:
                        q05Var.c(q05Var.v, 4);
                        return;
                    default:
                        iwb iwbVar2 = q05Var.d;
                        FrameLayout frameLayout22 = q05Var.g;
                        jl9 jl9Var4 = q05Var.b;
                        if (!q05Var.m.hasFocus()) {
                            wz5 K2 = wz5.K(jl9Var4, frameLayout22);
                            K2.b(2131231659, kh6.M0(2131749686, null), new i05(q05Var, (byte) 1), false);
                            K2.b(2131232508, kh6.M0(2131749687, null), new i05(q05Var, (byte) 2), false);
                            h45 h45Var = q05Var.I;
                            if (h45Var == null) {
                                h45Var = new h45(q05Var.c, new p05(v2e.l(iwbVar2)), iwbVar2, bm.M(6.0f));
                                q05Var.I = h45Var;
                            }
                            if (!h45Var.d(frameLayout22, q05Var.j, jl9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ((LinearLayout) this.v.a).setOnClickListener(new View.OnClickListener(this) {
            public final q05 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                q05 q05Var = this.b;
                switch (b) {
                    case 0:
                        q05Var.j();
                        q05Var.g();
                        bm.w1(q05Var.m);
                        q05Var.f.a.a0();
                        return;
                    case 1:
                        int length = q05Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q05Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.w1(editTextBoldCursor2);
                        q05Var.g();
                        return;
                    case 2:
                        jl9 jl9Var2 = q05Var.b;
                        gua simpleMenuOverlay = jl9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) q05Var.r.a).isAttachedToWindow()) {
                            wz5 K = wz5.K(jl9Var2, (LinearLayout) q05Var.r.a);
                            final jl9 jl9Var3 = q05Var.f.a;
                            al9 al9Var = jl9Var3.d;
                            zk9 zk9Var = al9Var.q;
                            zk9[] zk9VarArr = {zk9.c, zk9.d, zk9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                zk9 zk9Var2 = zk9VarArr[i2];
                                if (zk9Var == zk9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                int i3 = i;
                                K.h(new hj9(jl9Var3, zk9Var2, (byte) 7), kh6.M0(zk9Var2.b, null), z);
                                i2++;
                                i = i3;
                                b2 = b2;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b3 = b2;
                            if ((al9Var.f() ? 1 : 0) + (al9Var.g() ? 1 : 0) + (al9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final wd8 wd8Var = new wd8(jl9Var3, K, c8VarArr, (byte) 24);
                                if (al9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749385, null), al9Var.t);
                                    c8VarArr[b3] = K.B();
                                }
                                if (al9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749387, null), al9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (al9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = b3;
                                            wd8 wd8Var2 = wd8Var;
                                            jl9 jl9Var4 = jl9Var3;
                                            switch (b4) {
                                                case 0:
                                                    al9 al9Var2 = jl9Var4.d;
                                                    al9Var2.v(al9Var2.s, !al9Var2.t, al9Var2.u);
                                                    wd8Var2.run();
                                                    return;
                                                case 1:
                                                    al9 al9Var3 = jl9Var4.d;
                                                    al9Var3.v(!al9Var3.s, al9Var3.t, al9Var3.u);
                                                    wd8Var2.run();
                                                    return;
                                                default:
                                                    al9 al9Var4 = jl9Var4.d;
                                                    al9Var4.v(al9Var4.s, al9Var4.t, !al9Var4.u);
                                                    wd8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, kh6.M0(2131749384, null), al9Var.u);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                z41 z41Var = q05Var.H;
                                if (z41Var == null) {
                                    z41Var = new z41(q05Var, (LinearLayout) q05Var.r.a, simpleMenuOverlay);
                                    q05Var.H = z41Var;
                                }
                                K.p = new ky0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(z41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 3:
                        q05Var.c(q05Var.s, 1);
                        return;
                    case 4:
                        q05Var.c(q05Var.t, 2);
                        return;
                    case 5:
                        q05Var.c(q05Var.u, 3);
                        return;
                    case 6:
                        q05Var.c(q05Var.v, 4);
                        return;
                    default:
                        iwb iwbVar2 = q05Var.d;
                        FrameLayout frameLayout22 = q05Var.g;
                        jl9 jl9Var4 = q05Var.b;
                        if (!q05Var.m.hasFocus()) {
                            wz5 K2 = wz5.K(jl9Var4, frameLayout22);
                            K2.b(2131231659, kh6.M0(2131749686, null), new i05(q05Var, (byte) 1), false);
                            K2.b(2131232508, kh6.M0(2131749687, null), new i05(q05Var, (byte) 2), false);
                            h45 h45Var = q05Var.I;
                            if (h45Var == null) {
                                h45Var = new h45(q05Var.c, new p05(v2e.l(iwbVar2)), iwbVar2, bm.M(6.0f));
                                q05Var.I = h45Var;
                            }
                            if (!h45Var.d(frameLayout22, q05Var.j, jl9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        l2.addView((LinearLayout) this.r.a, k1f.o(-2, 28));
        l2.addView((LinearLayout) this.s.a, k1f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        o05 o05Var = new o05(parentActivity, (LinearLayout) this.t.a);
        this.w = o05Var;
        l2.addView(o05Var, k1f.o(-2, 28));
        l2.addView((LinearLayout) this.u.a, k1f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        l2.addView((LinearLayout) this.v.a, k1f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        horizontalScrollView.addView(l2, new FrameLayout.LayoutParams(-2, -1));
        frameLayout3.addView(horizontalScrollView, k1f.c(28.0f, -1));
        horizontalScrollView.setHorizontalFadingEdgeEnabled(true);
        horizontalScrollView.setFadingEdgeLength(bm.M(32.0f));
        m05Var.addView(frameLayout3, k1f.k(0.0f, 4.0f, 6.0f, 0.0f, -1, 28));
        this.h = m05Var;
        this.x = new a15(currentAccount);
        b15 b15Var = new b15(parentActivity, iwbVar, tm4Var, sm0Var, ceil);
        this.i = b15Var;
        b15Var.setVisibility(8);
        Objects.requireNonNull(lk9Var);
        b15Var.x = new ok4(lk9Var, (byte) 20);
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
        return kh6.G(i, str3, new Object[0]);
    }

    public static t7d e(Context context, int i, String str, boolean z) {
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
            ImageView k = bh4.k(context, i);
            k.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(k, k1f.t(16, 16, 16, 0, 0, 6, 0));
            obj.b = k;
        }
        y05 y05Var = new y05(context);
        obj.c = y05Var;
        y05Var.setTextSize(1, 14.0f);
        y05Var.setTypeface(bm.o());
        y05Var.setText(str);
        linearLayout.addView(y05Var, k1f.r(-2, -2, 16));
        if (z) {
            ImageView imageView = new ImageView(context);
            n05 n05Var = new n05();
            obj.d = n05Var;
            imageView.setImageDrawable(n05Var);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(imageView, k1f.t(18, 18, 16, 0, 0, 0, 0));
        }
        obj.a = linearLayout;
        w7f.b(linearLayout, 0.03f, 1.2f);
        return obj;
    }

    public final void a() {
        int i = nwb.G6;
        iwb iwbVar = this.d;
        int w0 = nwb.w0(i, iwbVar);
        int w02 = nwb.w0(nwb.y6, iwbVar);
        TextView textView = this.k;
        if (textView != null) {
            textView.setTextColor(w0);
        }
        TextView textView2 = this.l;
        if (textView2 != null) {
            textView2.setTextColor(w0);
        }
        ImageView imageView = this.p;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
        }
        EditTextBoldCursor editTextBoldCursor = this.m;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.setTextColor(w0);
            editTextBoldCursor.setHintTextColor(w02);
            editTextBoldCursor.setCursorColor(nwb.w0(nwb.Di, iwbVar));
        }
        TextView textView3 = this.n;
        if (textView3 != null) {
            textView3.setTextColor(w0);
            textView3.setBackground(new LayerDrawable(new Drawable[]{nwb.b0(bm.M(12.0f), nwb.r1(0.06f, w0)), nwb.Y(nwb.r1(0.1f, w0), bm.M(12.0f), bm.M(12.0f))}));
        }
        ImageView imageView2 = this.o;
        if (imageView2 != null) {
            this.q = w02;
            imageView2.setBackground(new InsetDrawable((Drawable) nwb.f0(nwb.r1(0.1f, w0), 1, -1), bm.M(18.66f), 0, bm.M(6.0f), 0));
            imageView2.invalidate();
        }
        t7d[] t7dVarArr = {this.r, this.s, this.t, this.u, this.v};
        int i2 = 0;
        for (int i3 = 5; i2 < i3; i3 = 5) {
            t7d t7dVar = t7dVarArr[i2];
            if (t7dVar != null) {
                ((LinearLayout) t7dVar.a).setBackground(new LayerDrawable(new Drawable[]{nwb.b0(bm.M(14.0f), nwb.r1(0.06f, w0)), nwb.Y(nwb.r1(0.1f, w0), bm.M(14.0f), bm.M(14.0f))}));
                ImageView imageView3 = (ImageView) t7dVar.b;
                if (imageView3 != null) {
                    imageView3.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                }
                ((y05) t7dVar.c).setTextColor(w0);
                n05 n05Var = (n05) t7dVar.d;
                if (n05Var != null) {
                    Paint paint = n05Var.a;
                    if (paint.getColor() != w0) {
                        paint.setColor(w0);
                        n05Var.invalidateSelf();
                    }
                }
            }
            i2++;
        }
        b15 b15Var = this.i;
        if (b15Var != null) {
            z05 z05Var = b15Var.n;
            int i4 = nwb.G6;
            iwb iwbVar2 = b15Var.d;
            b15Var.e = nwb.w0(i4, iwbVar2);
            int w03 = nwb.w0(nwb.y6, iwbVar2);
            b15Var.f = w03;
            b15Var.h.setTextColor(w03);
            for (int i5 = 0; i5 < z05Var.getChildCount(); i5++) {
                View childAt = z05Var.getChildAt(i5);
                if (childAt instanceof ViewGroup) {
                    childAt.setBackground(b15Var.b());
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                        if (viewGroup.getChildAt(i6) instanceof TextView) {
                            ((TextView) viewGroup.getChildAt(i6)).setTextColor(b15Var.e);
                        }
                    }
                }
            }
        }
    }

    public final void c(t7d t7dVar, int i) {
        if (this.b.getParentActivity() == null) {
            return;
        }
        this.G = t7dVar;
        jl9 jl9Var = this.f.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        jl9Var.l0(3);
                    }
                } else {
                    jl9Var.l0(2);
                }
            } else {
                jl9Var.n0();
            }
        } else {
            jl9Var.m0();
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
        jl9 jl9Var = this.f.a;
        jl9Var.M = null;
        jl9Var.d.w(trim);
        jl9Var.w0();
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
        ArrayList arrayList = s5b.v(this.e, false).H;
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
                a15 a15Var = this.x;
                if (h != null) {
                    a15Var.e(h.title);
                    a15Var.a(h.id);
                    return;
                }
                a15Var.getClass();
                String replace = trim.trim().replace('\n', ' ');
                if (!replace.isEmpty()) {
                    ArrayList d = a15Var.d();
                    for (int size = d.size() - 1; size >= 0; size--) {
                        if (((String) d.get(size)).equalsIgnoreCase(replace)) {
                            d.remove(size);
                        }
                    }
                    d.add(0, replace);
                    while (d.size() > 10) {
                        bh4.v(1, d);
                    }
                    a15Var.a.edit().putString("market_search_recent", TextUtils.join("\n", d)).apply();
                }
            }
        }
    }

    public final void j() {
        i05 i05Var = this.J;
        bm.r(i05Var);
        this.y = "";
        EditTextBoldCursor editTextBoldCursor = this.m;
        if (!editTextBoldCursor.getText().toString().equals(this.y)) {
            editTextBoldCursor.setText(this.y);
            bm.r(i05Var);
        }
    }

    public final void k() {
        String str;
        int i = this.e;
        s5b v = s5b.v(i, false);
        s5b v2 = s5b.v(i, true);
        if (!v.e) {
            str = "…";
        } else {
            str = kh6.E(v.m().amount, ',');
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
            this.n.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(t63.h).withEndAction(null).start();
            return;
        }
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(200L).setInterpolator(t63.h).withEndAction(new i05(this, (byte) 4)).start();
    }

    public final void m() {
        byte b;
        HashMap hashMap;
        ArrayList arrayList;
        LinearLayout a;
        lf0 lf0Var;
        String lowerCase;
        int i;
        int i2;
        TL_stars.StarGift starGift;
        EditTextBoldCursor editTextBoldCursor = this.m;
        boolean hasFocus = editTextBoldCursor.hasFocus();
        lk9 lk9Var = this.f;
        boolean z = false;
        b15 b15Var = this.i;
        if (hasFocus) {
            boolean z2 = this.A;
            String obj = editTextBoldCursor.getText().toString();
            ArrayList arrayList2 = new ArrayList();
            a15 a15Var = this.x;
            a15Var.getClass();
            b = 1;
            ArrayList arrayList3 = new ArrayList(a15Var.b().entrySet());
            Collections.sort(arrayList3, new l23((byte) 23));
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                arrayList4.add((Long) ((Map.Entry) obj2).getKey());
            }
            int size2 = arrayList4.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                Object obj3 = arrayList4.get(i5);
                i5++;
                long longValue = ((Long) obj3).longValue();
                ArrayList arrayList5 = s5b.v(this.e, z).H;
                int size3 = arrayList5.size();
                int i6 = 0;
                while (true) {
                    if (i6 < size3) {
                        Object obj4 = arrayList5.get(i6);
                        i6++;
                        starGift = (TL_stars.StarGift) obj4;
                        i = size2;
                        i2 = i4;
                        if (starGift != null && starGift.id == longValue) {
                            break;
                        }
                        size2 = i;
                        i4 = i2;
                    } else {
                        i = size2;
                        i2 = i4;
                        starGift = null;
                        break;
                    }
                }
                if (starGift == null) {
                    size2 = i;
                    i4 = i2;
                } else {
                    i4 = i2 + 1;
                    if (i4 > 3) {
                        break;
                    }
                    if (xwe.b(starGift.title, obj)) {
                        ?? obj5 = new Object();
                        long j = starGift.id;
                        obj5.a = j;
                        obj5.b = starGift.title;
                        TLRPC.Document x0 = lk9Var.a.x0(j);
                        if (x0 == null) {
                            x0 = starGift.getDocument();
                        }
                        obj5.c = x0;
                        arrayList2.add(obj5);
                    }
                    size2 = i;
                }
                z = false;
            }
            ArrayList arrayList6 = new ArrayList();
            ArrayList d = a15Var.d();
            int size4 = d.size();
            int i7 = 0;
            while (i7 < size4) {
                Object obj6 = d.get(i7);
                i7++;
                String str = (String) obj6;
                if (h(str) == null && xwe.b(str, obj)) {
                    arrayList6.add(str);
                }
            }
            ?? r1 = b15Var.n;
            ArrayList arrayList7 = new ArrayList();
            HashMap hashMap2 = new HashMap();
            int size5 = arrayList2.size();
            int i8 = 0;
            while (i8 < size5) {
                Object obj7 = arrayList2.get(i8);
                i8++;
                x05 x05Var = (x05) obj7;
                if (arrayList7.size() >= 10) {
                    break;
                }
                String str2 = "c" + x05Var.a;
                arrayList7.add(str2);
                hashMap2.put(str2, x05Var);
            }
            int size6 = arrayList6.size();
            int i9 = 0;
            while (i9 < size6) {
                Object obj8 = arrayList6.get(i9);
                i9++;
                String str3 = (String) obj8;
                if (arrayList7.size() >= 10) {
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
                    arrayList7.add(sb2);
                    hashMap2.put(sb2, str3);
                }
            }
            HashMap hashMap3 = new HashMap();
            for (int i10 = 0; i10 < r1.getChildCount(); i10++) {
                hashMap3.put((String) r1.getChildAt(i10).getTag(), r1.getChildAt(i10));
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
                        view.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setStartDelay(0L).setDuration(140L).setInterpolator(t63.i).withEndAction(new di4(r1, view, (byte) 14)).start();
                    } else {
                        r1.removeView(view);
                    }
                }
            }
            int i11 = 0;
            while (i11 < arrayList7.size()) {
                String str4 = (String) arrayList7.get(i11);
                View view2 = (View) hashMap3.get(str4);
                if (view2 == null) {
                    Object obj9 = hashMap2.get(str4);
                    if (obj9 instanceof x05) {
                        x05 x05Var2 = (x05) obj9;
                        a = b15Var.a();
                        a.setPadding(bm.M(5.0f), 0, bm.M(12.0f), 0);
                        lf0 lf0Var2 = new lf0(b15Var.getContext());
                        lf0Var2.getImageReceiver().M(0);
                        TLRPC.Document document = x05Var2.c;
                        if (document != null) {
                            hashMap = hashMap3;
                            arrayList = arrayList7;
                            lf0Var2.k(ws5.b(document), "20_20_firstframe", ws5.c(hf4.x(document.thumbs, bm.M(20.0f), false, null, false), document), "20_20", vr3.f(document, nwb.a7, 0.3f, null), document);
                            lf0Var = lf0Var2;
                        } else {
                            hashMap = hashMap3;
                            arrayList = arrayList7;
                            lf0Var = lf0Var2;
                        }
                        a.addView(lf0Var, k1f.t(20, 20, 16, 0, 0, 5, 0));
                        a.addView(b15Var.c(x05Var2.b), k1f.r(-2, -2, 16));
                        a.setOnClickListener(new tg3(b15Var, x05Var2, (byte) 22));
                        a.setOnLongClickListener(new v0(b15Var, x05Var2, (byte) 3));
                        a.setContentDescription(x05Var2.b);
                    } else {
                        hashMap = hashMap3;
                        arrayList = arrayList7;
                        String str5 = (String) obj9;
                        a = b15Var.a();
                        a.addView(b15Var.c(str5), k1f.r(-2, -2, 16));
                        a.setOnClickListener(new tg3(b15Var, str5, (byte) 21));
                        a.setOnLongClickListener(new v0(b15Var, str5, (byte) 2));
                        a.setContentDescription(str5);
                    }
                    a.setTag(str4);
                    r1.addView(a, Math.min(i11, r1.getChildCount()));
                    if (z2) {
                        a.setAlpha(0.0f);
                        a.setScaleX(0.7f);
                        a.setScaleY(0.7f);
                        a.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(60L).setDuration(220L).setInterpolator((t63) r1.d).start();
                    }
                } else {
                    hashMap = hashMap3;
                    arrayList = arrayList7;
                    if (r1.indexOfChild(view2) != i11) {
                        r1.removeView(view2);
                        r1.addView(view2, i11);
                    }
                }
                i11++;
                hashMap3 = hashMap;
                arrayList7 = arrayList;
            }
            r1.b = z2;
            b15Var.r = z2;
            hasFocus = !arrayList7.isEmpty();
        } else {
            b = 1;
        }
        if (hasFocus == this.A) {
            return;
        }
        this.A = hasFocus;
        b15Var.animate().cancel();
        if (hasFocus) {
            lk9Var.a.u0();
            b15Var.setVisibility(0);
            b15Var.setAlpha(0.0f);
            b15Var.setPivotY(0.0f);
            b15Var.setPivotX(b15Var.getWidth() / 2.0f);
            b15Var.setScaleX(0.96f);
            b15Var.setScaleY(0.96f);
            b15Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(t63.h).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final q05 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b2 = r2;
                    q05 q05Var = this.b;
                    switch (b2) {
                        case 0:
                            q05Var.f.a.u0();
                            return;
                        default:
                            q05Var.f.a.u0();
                            return;
                    }
                }
            }).withEndAction(null).start();
            return;
        }
        final byte b2 = b;
        b15Var.animate().alpha(0.0f).scaleX(0.97f).scaleY(0.97f).setDuration(150L).setInterpolator(t63.g).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final q05 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b22 = b2;
                q05 q05Var = this.b;
                switch (b22) {
                    case 0:
                        q05Var.f.a.u0();
                        return;
                    default:
                        q05Var.f.a.u0();
                        return;
                }
            }
        }).withEndAction(new i05(this, (byte) 3)).start();
    }
}
