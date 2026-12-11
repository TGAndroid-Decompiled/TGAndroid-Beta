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
    public k7d G;
    public z41 H;
    public h45 I;
    public final int a;
    public final bl9 b;
    public final oh0 c;
    public final ewb d;
    public final int e;
    public final dk9 f;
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
    public final k7d r;
    public final k7d s;
    public final k7d t;
    public final k7d u;
    public final k7d v;
    public final o05 w;
    public final a15 x;
    public String z;
    public String y = "";
    public boolean E = true;
    public final h05 J = new h05(this, (byte) 5);

    public q05(bl9 bl9Var, oh0 oh0Var, ewb ewbVar, dk9 dk9Var) {
        w64 w64Var = new w64(this, (byte) 7);
        this.b = bl9Var;
        this.c = oh0Var;
        this.d = ewbVar;
        int currentAccount = bl9Var.getCurrentAccount();
        this.e = currentAccount;
        this.f = dk9Var;
        Activity parentActivity = bl9Var.getParentActivity();
        xm0 l = o2e.l(ewbVar);
        int ceil = (int) Math.ceil(Math.abs(l.r) + (l.n * 3.5f));
        this.a = ceil;
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        int M = am.M(6.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setMinimumWidth(am.M(58.0f));
        rm0 c = oh0Var.d.c(frameLayout, o2e.l(ewbVar), false);
        c.s(am.M(23.0f));
        c.r(M);
        frameLayout.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.j = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(am.M(15.0f), 0, am.M(15.0f), 0);
        this.k = b(parentActivity, 2131232786);
        this.l = b(parentActivity, 2131231963);
        linearLayout.addView(this.k, b1f.r(-2, -2, 5));
        linearLayout.addView(this.l, b1f.t(-2, -2, 5, 0, 1, 0, 0));
        frameLayout.addView(linearLayout, b1f.c(-1.0f, -2));
        n7f.b(frameLayout, 0.04f, 1.5f);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final q05 b;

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
                q05 q05Var = this.b;
                switch (b) {
                    case 0:
                        bl9 bl9Var2 = q05Var.b;
                        zta simpleMenuOverlay = bl9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) q05Var.r.a).isAttachedToWindow()) {
                            uz5 K = uz5.K(bl9Var2, (LinearLayout) q05Var.r.a);
                            final bl9 bl9Var3 = q05Var.f.a;
                            sk9 sk9Var = bl9Var3.d;
                            rk9 rk9Var = sk9Var.q;
                            rk9[] rk9VarArr = {rk9.d, rk9.b, rk9.c, rk9.e};
                            int[] iArr = {2131749679, 2131749677, 2131749676, 2131749678};
                            int i = 0;
                            while (i < 4) {
                                rk9 rk9Var2 = rk9VarArr[i];
                                if (rk9Var == rk9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new yi9(bl9Var3, rk9Var2, (byte) 7), jh6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((sk9Var.f() ? 1 : 0) + (sk9Var.g() ? 1 : 0) + (sk9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final p98 p98Var = new p98(bl9Var3, K, c8VarArr, (byte) 26);
                                if (sk9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r3;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749377, null), sk9Var.t);
                                    c8VarArr[b4] = K.B();
                                }
                                if (sk9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r3;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749379, null), sk9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (sk9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749376, null), sk9Var.u);
                                    c8VarArr[3] = K.B();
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
                    case 1:
                        q05Var.c(q05Var.s, 1);
                        return;
                    case 2:
                        q05Var.c(q05Var.t, 2);
                        return;
                    case 3:
                        q05Var.c(q05Var.u, 3);
                        return;
                    case 4:
                        q05Var.c(q05Var.v, 4);
                        return;
                    case 5:
                        ewb ewbVar2 = q05Var.d;
                        FrameLayout frameLayout2 = q05Var.g;
                        bl9 bl9Var4 = q05Var.b;
                        if (!q05Var.m.hasFocus()) {
                            uz5 K2 = uz5.K(bl9Var4, frameLayout2);
                            K2.b(2131231659, jh6.M0(2131749686, null), new h05(q05Var, (byte) 2), false);
                            K2.b(2131232508, jh6.M0(2131749687, null), new h05(q05Var, (byte) 3), false);
                            h45 h45Var = q05Var.I;
                            if (h45Var == null) {
                                h45Var = new h45(q05Var.c, new p05(o2e.l(ewbVar2)), ewbVar2, am.M(6.0f));
                                q05Var.I = h45Var;
                            }
                            if (!h45Var.d(frameLayout2, q05Var.j, bl9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        q05Var.j();
                        q05Var.g();
                        am.w1(q05Var.m);
                        q05Var.f.a.d0();
                        return;
                    default:
                        int length = q05Var.m.length();
                        EditTextBoldCursor editTextBoldCursor = q05Var.m;
                        if (length > 0) {
                            editTextBoldCursor.setText("");
                            return;
                        }
                        am.w1(editTextBoldCursor);
                        q05Var.g();
                        return;
                }
            }
        });
        this.g = frameLayout;
        m05 m05Var = new m05(this, parentActivity, ceil);
        tm0 tm0Var = oh0Var.c;
        rm0 c2 = tm0Var.c(m05Var, o2e.l(ewbVar), false);
        c2.s(am.M(18.0f));
        c2.r(ceil);
        m05Var.setBackground(c2);
        m05Var.setOrientation(1);
        m05Var.setPadding(am.M(7.0f) + ceil, am.M(4.0f) + ceil, ceil, am.M(7.0f) + ceil);
        m05Var.setClickable(true);
        FrameLayout frameLayout2 = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        this.p = imageView;
        imageView.setImageResource(2131232531);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        frameLayout2.addView(imageView, b1f.d(24, 24.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        this.m = editTextBoldCursor;
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setHint(jh6.M0(2131749684, null));
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorSize(am.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new d7(this, (byte) 25));
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 12));
        editTextBoldCursor.setOnFocusChangeListener(new l05(this, editTextBoldCursor, (byte) 0));
        frameLayout2.addView(editTextBoldCursor, b1f.d(-1, -1.0f, 119, 37.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        this.n.setTypeface(am.o());
        this.n.setGravity(17);
        this.n.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
        this.n.setText(jh6.M0(2131752060, null));
        this.n.setVisibility(8);
        n7f.a(this.n);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final q05 b;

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
                q05 q05Var = this.b;
                switch (b) {
                    case 0:
                        bl9 bl9Var2 = q05Var.b;
                        zta simpleMenuOverlay = bl9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) q05Var.r.a).isAttachedToWindow()) {
                            uz5 K = uz5.K(bl9Var2, (LinearLayout) q05Var.r.a);
                            final bl9 bl9Var3 = q05Var.f.a;
                            sk9 sk9Var = bl9Var3.d;
                            rk9 rk9Var = sk9Var.q;
                            rk9[] rk9VarArr = {rk9.d, rk9.b, rk9.c, rk9.e};
                            int[] iArr = {2131749679, 2131749677, 2131749676, 2131749678};
                            int i = 0;
                            while (i < 4) {
                                rk9 rk9Var2 = rk9VarArr[i];
                                if (rk9Var == rk9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new yi9(bl9Var3, rk9Var2, (byte) 7), jh6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((sk9Var.f() ? 1 : 0) + (sk9Var.g() ? 1 : 0) + (sk9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final p98 p98Var = new p98(bl9Var3, K, c8VarArr, (byte) 26);
                                if (sk9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749377, null), sk9Var.t);
                                    c8VarArr[b4] = K.B();
                                }
                                if (sk9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749379, null), sk9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (sk9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749376, null), sk9Var.u);
                                    c8VarArr[3] = K.B();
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
                    case 1:
                        q05Var.c(q05Var.s, 1);
                        return;
                    case 2:
                        q05Var.c(q05Var.t, 2);
                        return;
                    case 3:
                        q05Var.c(q05Var.u, 3);
                        return;
                    case 4:
                        q05Var.c(q05Var.v, 4);
                        return;
                    case 5:
                        ewb ewbVar2 = q05Var.d;
                        FrameLayout frameLayout22 = q05Var.g;
                        bl9 bl9Var4 = q05Var.b;
                        if (!q05Var.m.hasFocus()) {
                            uz5 K2 = uz5.K(bl9Var4, frameLayout22);
                            K2.b(2131231659, jh6.M0(2131749686, null), new h05(q05Var, (byte) 2), false);
                            K2.b(2131232508, jh6.M0(2131749687, null), new h05(q05Var, (byte) 3), false);
                            h45 h45Var = q05Var.I;
                            if (h45Var == null) {
                                h45Var = new h45(q05Var.c, new p05(o2e.l(ewbVar2)), ewbVar2, am.M(6.0f));
                                q05Var.I = h45Var;
                            }
                            if (!h45Var.d(frameLayout22, q05Var.j, bl9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        q05Var.j();
                        q05Var.g();
                        am.w1(q05Var.m);
                        q05Var.f.a.d0();
                        return;
                    default:
                        int length = q05Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q05Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        am.w1(editTextBoldCursor2);
                        q05Var.g();
                        return;
                }
            }
        });
        frameLayout2.addView(this.n, b1f.d(-2, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        ImageView imageView2 = new ImageView(parentActivity);
        this.o = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this);
        f7Var.f = am.M(6.0f);
        this.o.setImageDrawable(f7Var);
        this.o.setPadding(am.M(18.66f), 0, am.M(6.0f), 0);
        this.o.setContentDescription(jh6.M0(2131752058, null));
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
                String str = null;
                boolean z2 = false;
                byte b2 = 2;
                q05 q05Var = this.b;
                switch (b) {
                    case 0:
                        bl9 bl9Var2 = q05Var.b;
                        zta simpleMenuOverlay = bl9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) q05Var.r.a).isAttachedToWindow()) {
                            uz5 K = uz5.K(bl9Var2, (LinearLayout) q05Var.r.a);
                            final bl9 bl9Var3 = q05Var.f.a;
                            sk9 sk9Var = bl9Var3.d;
                            rk9 rk9Var = sk9Var.q;
                            rk9[] rk9VarArr = {rk9.d, rk9.b, rk9.c, rk9.e};
                            int[] iArr = {2131749679, 2131749677, 2131749676, 2131749678};
                            int i = 0;
                            while (i < 4) {
                                rk9 rk9Var2 = rk9VarArr[i];
                                if (rk9Var == rk9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new yi9(bl9Var3, rk9Var2, (byte) 7), jh6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((sk9Var.f() ? 1 : 0) + (sk9Var.g() ? 1 : 0) + (sk9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final p98 p98Var = new p98(bl9Var3, K, c8VarArr, (byte) 26);
                                if (sk9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749377, null), sk9Var.t);
                                    c8VarArr[b4] = K.B();
                                }
                                if (sk9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749379, null), sk9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (sk9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749376, null), sk9Var.u);
                                    c8VarArr[3] = K.B();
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
                    case 1:
                        q05Var.c(q05Var.s, 1);
                        return;
                    case 2:
                        q05Var.c(q05Var.t, 2);
                        return;
                    case 3:
                        q05Var.c(q05Var.u, 3);
                        return;
                    case 4:
                        q05Var.c(q05Var.v, 4);
                        return;
                    case 5:
                        ewb ewbVar2 = q05Var.d;
                        FrameLayout frameLayout22 = q05Var.g;
                        bl9 bl9Var4 = q05Var.b;
                        if (!q05Var.m.hasFocus()) {
                            uz5 K2 = uz5.K(bl9Var4, frameLayout22);
                            K2.b(2131231659, jh6.M0(2131749686, null), new h05(q05Var, (byte) 2), false);
                            K2.b(2131232508, jh6.M0(2131749687, null), new h05(q05Var, (byte) 3), false);
                            h45 h45Var = q05Var.I;
                            if (h45Var == null) {
                                h45Var = new h45(q05Var.c, new p05(o2e.l(ewbVar2)), ewbVar2, am.M(6.0f));
                                q05Var.I = h45Var;
                            }
                            if (!h45Var.d(frameLayout22, q05Var.j, bl9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        q05Var.j();
                        q05Var.g();
                        am.w1(q05Var.m);
                        q05Var.f.a.d0();
                        return;
                    default:
                        int length = q05Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q05Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        am.w1(editTextBoldCursor2);
                        q05Var.g();
                        return;
                }
            }
        });
        frameLayout2.addView(this.o, b1f.e(54, 40, 21));
        frameLayout2.setOnClickListener(new k(editTextBoldCursor, (byte) 1));
        m05Var.addView(frameLayout2, b1f.o(-1, 40));
        FrameLayout frameLayout3 = new FrameLayout(parentActivity);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(parentActivity);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        LinearLayout l2 = ku2.l(parentActivity, 0);
        this.r = e(parentActivity, 2131231958, jh6.M0(2131745797, null), false);
        this.s = e(parentActivity, 0, jh6.M0(2131749969, null), true);
        this.t = e(parentActivity, 0, jh6.M0(2131749965, null), true);
        this.u = e(parentActivity, 0, jh6.M0(2131749973, null), true);
        this.v = e(parentActivity, 0, jh6.M0(2131749961, null), true);
        ((LinearLayout) this.r.a).setOnClickListener(new View.OnClickListener(this) {
            public final q05 b;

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
                q05 q05Var = this.b;
                switch (b) {
                    case 0:
                        bl9 bl9Var2 = q05Var.b;
                        zta simpleMenuOverlay = bl9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) q05Var.r.a).isAttachedToWindow()) {
                            uz5 K = uz5.K(bl9Var2, (LinearLayout) q05Var.r.a);
                            final bl9 bl9Var3 = q05Var.f.a;
                            sk9 sk9Var = bl9Var3.d;
                            rk9 rk9Var = sk9Var.q;
                            rk9[] rk9VarArr = {rk9.d, rk9.b, rk9.c, rk9.e};
                            int[] iArr = {2131749679, 2131749677, 2131749676, 2131749678};
                            int i = 0;
                            while (i < 4) {
                                rk9 rk9Var2 = rk9VarArr[i];
                                if (rk9Var == rk9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new yi9(bl9Var3, rk9Var2, (byte) 7), jh6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((sk9Var.f() ? 1 : 0) + (sk9Var.g() ? 1 : 0) + (sk9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final p98 p98Var = new p98(bl9Var3, K, c8VarArr, (byte) 26);
                                if (sk9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749377, null), sk9Var.t);
                                    c8VarArr[b4] = K.B();
                                }
                                if (sk9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749379, null), sk9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (sk9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749376, null), sk9Var.u);
                                    c8VarArr[3] = K.B();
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
                    case 1:
                        q05Var.c(q05Var.s, 1);
                        return;
                    case 2:
                        q05Var.c(q05Var.t, 2);
                        return;
                    case 3:
                        q05Var.c(q05Var.u, 3);
                        return;
                    case 4:
                        q05Var.c(q05Var.v, 4);
                        return;
                    case 5:
                        ewb ewbVar2 = q05Var.d;
                        FrameLayout frameLayout22 = q05Var.g;
                        bl9 bl9Var4 = q05Var.b;
                        if (!q05Var.m.hasFocus()) {
                            uz5 K2 = uz5.K(bl9Var4, frameLayout22);
                            K2.b(2131231659, jh6.M0(2131749686, null), new h05(q05Var, (byte) 2), false);
                            K2.b(2131232508, jh6.M0(2131749687, null), new h05(q05Var, (byte) 3), false);
                            h45 h45Var = q05Var.I;
                            if (h45Var == null) {
                                h45Var = new h45(q05Var.c, new p05(o2e.l(ewbVar2)), ewbVar2, am.M(6.0f));
                                q05Var.I = h45Var;
                            }
                            if (!h45Var.d(frameLayout22, q05Var.j, bl9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        q05Var.j();
                        q05Var.g();
                        am.w1(q05Var.m);
                        q05Var.f.a.d0();
                        return;
                    default:
                        int length = q05Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q05Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        am.w1(editTextBoldCursor2);
                        q05Var.g();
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
                String str = null;
                boolean z2 = false;
                byte b2 = 2;
                q05 q05Var = this.b;
                switch (b) {
                    case 0:
                        bl9 bl9Var2 = q05Var.b;
                        zta simpleMenuOverlay = bl9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) q05Var.r.a).isAttachedToWindow()) {
                            uz5 K = uz5.K(bl9Var2, (LinearLayout) q05Var.r.a);
                            final bl9 bl9Var3 = q05Var.f.a;
                            sk9 sk9Var = bl9Var3.d;
                            rk9 rk9Var = sk9Var.q;
                            rk9[] rk9VarArr = {rk9.d, rk9.b, rk9.c, rk9.e};
                            int[] iArr = {2131749679, 2131749677, 2131749676, 2131749678};
                            int i = 0;
                            while (i < 4) {
                                rk9 rk9Var2 = rk9VarArr[i];
                                if (rk9Var == rk9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new yi9(bl9Var3, rk9Var2, (byte) 7), jh6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((sk9Var.f() ? 1 : 0) + (sk9Var.g() ? 1 : 0) + (sk9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final p98 p98Var = new p98(bl9Var3, K, c8VarArr, (byte) 26);
                                if (sk9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749377, null), sk9Var.t);
                                    c8VarArr[b4] = K.B();
                                }
                                if (sk9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749379, null), sk9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (sk9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749376, null), sk9Var.u);
                                    c8VarArr[3] = K.B();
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
                    case 1:
                        q05Var.c(q05Var.s, 1);
                        return;
                    case 2:
                        q05Var.c(q05Var.t, 2);
                        return;
                    case 3:
                        q05Var.c(q05Var.u, 3);
                        return;
                    case 4:
                        q05Var.c(q05Var.v, 4);
                        return;
                    case 5:
                        ewb ewbVar2 = q05Var.d;
                        FrameLayout frameLayout22 = q05Var.g;
                        bl9 bl9Var4 = q05Var.b;
                        if (!q05Var.m.hasFocus()) {
                            uz5 K2 = uz5.K(bl9Var4, frameLayout22);
                            K2.b(2131231659, jh6.M0(2131749686, null), new h05(q05Var, (byte) 2), false);
                            K2.b(2131232508, jh6.M0(2131749687, null), new h05(q05Var, (byte) 3), false);
                            h45 h45Var = q05Var.I;
                            if (h45Var == null) {
                                h45Var = new h45(q05Var.c, new p05(o2e.l(ewbVar2)), ewbVar2, am.M(6.0f));
                                q05Var.I = h45Var;
                            }
                            if (!h45Var.d(frameLayout22, q05Var.j, bl9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        q05Var.j();
                        q05Var.g();
                        am.w1(q05Var.m);
                        q05Var.f.a.d0();
                        return;
                    default:
                        int length = q05Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q05Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        am.w1(editTextBoldCursor2);
                        q05Var.g();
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
                String str = null;
                boolean z2 = false;
                byte b2 = 2;
                q05 q05Var = this.b;
                switch (b) {
                    case 0:
                        bl9 bl9Var2 = q05Var.b;
                        zta simpleMenuOverlay = bl9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) q05Var.r.a).isAttachedToWindow()) {
                            uz5 K = uz5.K(bl9Var2, (LinearLayout) q05Var.r.a);
                            final bl9 bl9Var3 = q05Var.f.a;
                            sk9 sk9Var = bl9Var3.d;
                            rk9 rk9Var = sk9Var.q;
                            rk9[] rk9VarArr = {rk9.d, rk9.b, rk9.c, rk9.e};
                            int[] iArr = {2131749679, 2131749677, 2131749676, 2131749678};
                            int i = 0;
                            while (i < 4) {
                                rk9 rk9Var2 = rk9VarArr[i];
                                if (rk9Var == rk9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new yi9(bl9Var3, rk9Var2, (byte) 7), jh6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((sk9Var.f() ? 1 : 0) + (sk9Var.g() ? 1 : 0) + (sk9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final p98 p98Var = new p98(bl9Var3, K, c8VarArr, (byte) 26);
                                if (sk9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749377, null), sk9Var.t);
                                    c8VarArr[b4] = K.B();
                                }
                                if (sk9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749379, null), sk9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (sk9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749376, null), sk9Var.u);
                                    c8VarArr[3] = K.B();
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
                    case 1:
                        q05Var.c(q05Var.s, 1);
                        return;
                    case 2:
                        q05Var.c(q05Var.t, 2);
                        return;
                    case 3:
                        q05Var.c(q05Var.u, 3);
                        return;
                    case 4:
                        q05Var.c(q05Var.v, 4);
                        return;
                    case 5:
                        ewb ewbVar2 = q05Var.d;
                        FrameLayout frameLayout22 = q05Var.g;
                        bl9 bl9Var4 = q05Var.b;
                        if (!q05Var.m.hasFocus()) {
                            uz5 K2 = uz5.K(bl9Var4, frameLayout22);
                            K2.b(2131231659, jh6.M0(2131749686, null), new h05(q05Var, (byte) 2), false);
                            K2.b(2131232508, jh6.M0(2131749687, null), new h05(q05Var, (byte) 3), false);
                            h45 h45Var = q05Var.I;
                            if (h45Var == null) {
                                h45Var = new h45(q05Var.c, new p05(o2e.l(ewbVar2)), ewbVar2, am.M(6.0f));
                                q05Var.I = h45Var;
                            }
                            if (!h45Var.d(frameLayout22, q05Var.j, bl9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        q05Var.j();
                        q05Var.g();
                        am.w1(q05Var.m);
                        q05Var.f.a.d0();
                        return;
                    default:
                        int length = q05Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q05Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        am.w1(editTextBoldCursor2);
                        q05Var.g();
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
                String str = null;
                boolean z2 = false;
                byte b2 = 2;
                q05 q05Var = this.b;
                switch (b) {
                    case 0:
                        bl9 bl9Var2 = q05Var.b;
                        zta simpleMenuOverlay = bl9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) q05Var.r.a).isAttachedToWindow()) {
                            uz5 K = uz5.K(bl9Var2, (LinearLayout) q05Var.r.a);
                            final bl9 bl9Var3 = q05Var.f.a;
                            sk9 sk9Var = bl9Var3.d;
                            rk9 rk9Var = sk9Var.q;
                            rk9[] rk9VarArr = {rk9.d, rk9.b, rk9.c, rk9.e};
                            int[] iArr = {2131749679, 2131749677, 2131749676, 2131749678};
                            int i = 0;
                            while (i < 4) {
                                rk9 rk9Var2 = rk9VarArr[i];
                                if (rk9Var == rk9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new yi9(bl9Var3, rk9Var2, (byte) 7), jh6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((sk9Var.f() ? 1 : 0) + (sk9Var.g() ? 1 : 0) + (sk9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final p98 p98Var = new p98(bl9Var3, K, c8VarArr, (byte) 26);
                                if (sk9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749377, null), sk9Var.t);
                                    c8VarArr[b4] = K.B();
                                }
                                if (sk9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749379, null), sk9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (sk9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749376, null), sk9Var.u);
                                    c8VarArr[3] = K.B();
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
                    case 1:
                        q05Var.c(q05Var.s, 1);
                        return;
                    case 2:
                        q05Var.c(q05Var.t, 2);
                        return;
                    case 3:
                        q05Var.c(q05Var.u, 3);
                        return;
                    case 4:
                        q05Var.c(q05Var.v, 4);
                        return;
                    case 5:
                        ewb ewbVar2 = q05Var.d;
                        FrameLayout frameLayout22 = q05Var.g;
                        bl9 bl9Var4 = q05Var.b;
                        if (!q05Var.m.hasFocus()) {
                            uz5 K2 = uz5.K(bl9Var4, frameLayout22);
                            K2.b(2131231659, jh6.M0(2131749686, null), new h05(q05Var, (byte) 2), false);
                            K2.b(2131232508, jh6.M0(2131749687, null), new h05(q05Var, (byte) 3), false);
                            h45 h45Var = q05Var.I;
                            if (h45Var == null) {
                                h45Var = new h45(q05Var.c, new p05(o2e.l(ewbVar2)), ewbVar2, am.M(6.0f));
                                q05Var.I = h45Var;
                            }
                            if (!h45Var.d(frameLayout22, q05Var.j, bl9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        q05Var.j();
                        q05Var.g();
                        am.w1(q05Var.m);
                        q05Var.f.a.d0();
                        return;
                    default:
                        int length = q05Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q05Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        am.w1(editTextBoldCursor2);
                        q05Var.g();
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
                String str = null;
                boolean z2 = false;
                byte b2 = 2;
                q05 q05Var = this.b;
                switch (b) {
                    case 0:
                        bl9 bl9Var2 = q05Var.b;
                        zta simpleMenuOverlay = bl9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) q05Var.r.a).isAttachedToWindow()) {
                            uz5 K = uz5.K(bl9Var2, (LinearLayout) q05Var.r.a);
                            final bl9 bl9Var3 = q05Var.f.a;
                            sk9 sk9Var = bl9Var3.d;
                            rk9 rk9Var = sk9Var.q;
                            rk9[] rk9VarArr = {rk9.d, rk9.b, rk9.c, rk9.e};
                            int[] iArr = {2131749679, 2131749677, 2131749676, 2131749678};
                            int i = 0;
                            while (i < 4) {
                                rk9 rk9Var2 = rk9VarArr[i];
                                if (rk9Var == rk9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new yi9(bl9Var3, rk9Var2, (byte) 7), jh6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((sk9Var.f() ? 1 : 0) + (sk9Var.g() ? 1 : 0) + (sk9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final p98 p98Var = new p98(bl9Var3, K, c8VarArr, (byte) 26);
                                if (sk9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749377, null), sk9Var.t);
                                    c8VarArr[b4] = K.B();
                                }
                                if (sk9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749379, null), sk9Var.s);
                                    c8VarArr[1] = K.B();
                                }
                                if (sk9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            p98 p98Var2 = p98Var;
                                            bl9 bl9Var4 = bl9Var3;
                                            switch (b5) {
                                                case 0:
                                                    sk9 sk9Var2 = bl9Var4.d;
                                                    sk9Var2.t(sk9Var2.s, !sk9Var2.t, sk9Var2.u);
                                                    p98Var2.run();
                                                    return;
                                                case 1:
                                                    sk9 sk9Var3 = bl9Var4.d;
                                                    sk9Var3.t(!sk9Var3.s, sk9Var3.t, sk9Var3.u);
                                                    p98Var2.run();
                                                    return;
                                                default:
                                                    sk9 sk9Var4 = bl9Var4.d;
                                                    sk9Var4.t(sk9Var4.s, sk9Var4.t, !sk9Var4.u);
                                                    p98Var2.run();
                                                    return;
                                            }
                                        }
                                    }, jh6.M0(2131749376, null), sk9Var.u);
                                    c8VarArr[3] = K.B();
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
                    case 1:
                        q05Var.c(q05Var.s, 1);
                        return;
                    case 2:
                        q05Var.c(q05Var.t, 2);
                        return;
                    case 3:
                        q05Var.c(q05Var.u, 3);
                        return;
                    case 4:
                        q05Var.c(q05Var.v, 4);
                        return;
                    case 5:
                        ewb ewbVar2 = q05Var.d;
                        FrameLayout frameLayout22 = q05Var.g;
                        bl9 bl9Var4 = q05Var.b;
                        if (!q05Var.m.hasFocus()) {
                            uz5 K2 = uz5.K(bl9Var4, frameLayout22);
                            K2.b(2131231659, jh6.M0(2131749686, null), new h05(q05Var, (byte) 2), false);
                            K2.b(2131232508, jh6.M0(2131749687, null), new h05(q05Var, (byte) 3), false);
                            h45 h45Var = q05Var.I;
                            if (h45Var == null) {
                                h45Var = new h45(q05Var.c, new p05(o2e.l(ewbVar2)), ewbVar2, am.M(6.0f));
                                q05Var.I = h45Var;
                            }
                            if (!h45Var.d(frameLayout22, q05Var.j, bl9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        q05Var.j();
                        q05Var.g();
                        am.w1(q05Var.m);
                        q05Var.f.a.d0();
                        return;
                    default:
                        int length = q05Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q05Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        am.w1(editTextBoldCursor2);
                        q05Var.g();
                        return;
                }
            }
        });
        l2.addView((LinearLayout) this.r.a, b1f.o(-2, 28));
        l2.addView((LinearLayout) this.s.a, b1f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        o05 o05Var = new o05(parentActivity, (LinearLayout) this.t.a);
        this.w = o05Var;
        l2.addView(o05Var, b1f.o(-2, 28));
        l2.addView((LinearLayout) this.u.a, b1f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        l2.addView((LinearLayout) this.v.a, b1f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        horizontalScrollView.addView(l2, new FrameLayout.LayoutParams(-2, -1));
        frameLayout3.addView(horizontalScrollView, b1f.c(28.0f, -1));
        horizontalScrollView.setHorizontalFadingEdgeEnabled(true);
        horizontalScrollView.setFadingEdgeLength(am.M(32.0f));
        m05Var.addView(frameLayout3, b1f.k(0.0f, 4.0f, 6.0f, 0.0f, -1, 28));
        this.h = m05Var;
        this.x = new a15(currentAccount);
        b15 b15Var = new b15(parentActivity, ewbVar, w64Var, tm0Var, ceil);
        this.i = b15Var;
        b15Var.setVisibility(8);
        Objects.requireNonNull(dk9Var);
        b15Var.x = new wk4(dk9Var, (byte) 17);
        a();
        k();
    }

    public static TextView b(Context context, int i) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(am.o());
        textView.setIncludeFontPadding(false);
        textView.setSingleLine();
        textView.setGravity(21);
        Drawable mutate = context.getResources().getDrawable(i).mutate();
        mutate.setBounds(0, 0, am.M(13.0f), am.M(13.0f));
        textView.setCompoundDrawables(mutate, null, null, null);
        textView.setCompoundDrawablePadding(am.M(2.0f));
        return textView;
    }

    public static String d(String str, int i, String str2, String str3) {
        if (i <= 0) {
            return str;
        }
        if (i == 1 && str2 != null) {
            return str2;
        }
        return jh6.G(i, str3, new Object[0]);
    }

    public static k7d e(Context context, int i, String str, boolean z) {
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
        int M = am.M(f);
        if (z) {
            f2 = 5.0f;
        } else {
            f2 = 10.0f;
        }
        linearLayout.setPadding(M, 0, am.M(f2), 0);
        if (i != 0) {
            ImageView k = ah4.k(context, i);
            k.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(k, b1f.t(16, 16, 16, 0, 0, 6, 0));
            obj.b = k;
        }
        y05 y05Var = new y05(context);
        obj.c = y05Var;
        y05Var.setTextSize(1, 14.0f);
        y05Var.setTypeface(am.o());
        y05Var.setText(str);
        linearLayout.addView(y05Var, b1f.r(-2, -2, 16));
        if (z) {
            ImageView imageView = new ImageView(context);
            n05 n05Var = new n05();
            obj.d = n05Var;
            imageView.setImageDrawable(n05Var);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(imageView, b1f.t(18, 18, 16, 0, 0, 0, 0));
        }
        obj.a = linearLayout;
        n7f.b(linearLayout, 0.03f, 1.2f);
        return obj;
    }

    public final void a() {
        int i = jwb.G6;
        ewb ewbVar = this.d;
        int w0 = jwb.w0(i, ewbVar);
        int w02 = jwb.w0(jwb.y6, ewbVar);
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
            editTextBoldCursor.setCursorColor(jwb.w0(jwb.Di, ewbVar));
        }
        TextView textView3 = this.n;
        if (textView3 != null) {
            textView3.setTextColor(w0);
            textView3.setBackground(new LayerDrawable(new Drawable[]{jwb.b0(am.M(12.0f), jwb.r1(0.06f, w0)), jwb.Y(jwb.r1(0.1f, w0), am.M(12.0f), am.M(12.0f))}));
        }
        ImageView imageView2 = this.o;
        if (imageView2 != null) {
            this.q = w02;
            imageView2.setBackground(new InsetDrawable((Drawable) jwb.f0(jwb.r1(0.1f, w0), 1, -1), am.M(18.66f), 0, am.M(6.0f), 0));
            imageView2.invalidate();
        }
        k7d[] k7dVarArr = {this.r, this.s, this.t, this.u, this.v};
        int i2 = 0;
        for (int i3 = 5; i2 < i3; i3 = 5) {
            k7d k7dVar = k7dVarArr[i2];
            if (k7dVar != null) {
                ((LinearLayout) k7dVar.a).setBackground(new LayerDrawable(new Drawable[]{jwb.b0(am.M(14.0f), jwb.r1(0.06f, w0)), jwb.Y(jwb.r1(0.1f, w0), am.M(14.0f), am.M(14.0f))}));
                ImageView imageView3 = (ImageView) k7dVar.b;
                if (imageView3 != null) {
                    imageView3.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                }
                ((y05) k7dVar.c).setTextColor(w0);
                n05 n05Var = (n05) k7dVar.d;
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
            int i4 = jwb.G6;
            ewb ewbVar2 = b15Var.d;
            b15Var.e = jwb.w0(i4, ewbVar2);
            int w03 = jwb.w0(jwb.y6, ewbVar2);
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

    public final void c(k7d k7dVar, int i) {
        if (this.b.getParentActivity() == null) {
            return;
        }
        this.G = k7dVar;
        bl9 bl9Var = this.f.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        bl9Var.r0(3);
                    }
                } else {
                    bl9Var.r0(2);
                }
            } else {
                bl9Var.u0();
            }
        } else {
            bl9Var.s0();
        }
        this.G = null;
    }

    public final void f() {
        String trim;
        am.r(this.J);
        String str = this.y;
        if (str == null) {
            trim = "";
        } else {
            trim = str.trim();
        }
        bl9 bl9Var = this.f.a;
        bl9Var.K = null;
        bl9Var.M = null;
        bl9Var.d.u(trim);
        bl9Var.C0();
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
        ArrayList arrayList = o5b.v(this.e, false).H;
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
                        ah4.v(1, d);
                    }
                    a15Var.a.edit().putString("market_search_recent", TextUtils.join("\n", d)).apply();
                }
            }
        }
    }

    public final void j() {
        h05 h05Var = this.J;
        am.r(h05Var);
        this.y = "";
        EditTextBoldCursor editTextBoldCursor = this.m;
        if (!editTextBoldCursor.getText().toString().equals(this.y)) {
            editTextBoldCursor.setText(this.y);
            am.r(h05Var);
        }
    }

    public final void k() {
        String str;
        int i = this.e;
        o5b v = o5b.v(i, false);
        o5b v2 = o5b.v(i, true);
        if (!v.e) {
            str = "…";
        } else {
            str = jh6.E(v.m().amount, ',');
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
            this.n.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(r63.h).withEndAction(null).start();
            return;
        }
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(200L).setInterpolator(r63.h).withEndAction(new h05(this, (byte) 0)).start();
    }

    public final void m() {
        b15 b15Var;
        byte b;
        b15 b15Var2;
        HashMap hashMap;
        LinearLayout a;
        lf0 lf0Var;
        String lowerCase;
        TL_stars.StarGift starGift;
        EditTextBoldCursor editTextBoldCursor = this.m;
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean z = false;
        b15 b15Var3 = this.i;
        if (hasFocus) {
            boolean z2 = this.A;
            String obj = editTextBoldCursor.getText().toString();
            ArrayList arrayList = new ArrayList();
            a15 a15Var = this.x;
            a15Var.getClass();
            ArrayList arrayList2 = new ArrayList(a15Var.b().entrySet());
            Collections.sort(arrayList2, new j23((byte) 23));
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
                    ?? r15 = o5b.v(this.e, z).H;
                    int size3 = r15.size();
                    int i4 = z;
                    while (true) {
                        if (i4 < size3) {
                            Object obj4 = r15.get(i4);
                            int i5 = i4 + 1;
                            starGift = (TL_stars.StarGift) obj4;
                            b15Var2 = b15Var3;
                            if (starGift != null && starGift.id == longValue) {
                                break;
                            }
                            b15Var3 = b15Var2;
                            i4 = i5;
                        } else {
                            b15Var2 = b15Var3;
                            starGift = null;
                            break;
                        }
                    }
                    if (starGift != null) {
                        i2++;
                        if (i2 > 3) {
                            break;
                        } else if (pwe.b(starGift.title, obj)) {
                            ?? obj5 = new Object();
                            obj5.a = starGift.id;
                            obj5.b = starGift.title;
                            obj5.c = starGift.getDocument();
                            arrayList.add(obj5);
                        }
                    }
                    b15Var3 = b15Var2;
                    z = false;
                } else {
                    b15Var2 = b15Var3;
                    break;
                }
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList d = a15Var.d();
            int size4 = d.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj6 = d.get(i6);
                i6++;
                String str = (String) obj6;
                if (h(str) == null && pwe.b(str, obj)) {
                    arrayList4.add(str);
                }
            }
            b15Var = b15Var2;
            ?? r1 = b15Var.n;
            ArrayList arrayList5 = new ArrayList();
            HashMap hashMap2 = new HashMap();
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj7 = arrayList.get(i7);
                i7++;
                x05 x05Var = (x05) obj7;
                if (arrayList5.size() >= 10) {
                    break;
                }
                String str2 = "c" + x05Var.a;
                arrayList5.add(str2);
                hashMap2.put(str2, x05Var);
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
                        view.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setStartDelay(0L).setDuration(140L).setInterpolator(r63.i).withEndAction(new ci4(r1, view, (byte) 14)).start();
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
                    if (obj9 instanceof x05) {
                        x05 x05Var2 = (x05) obj9;
                        a = b15Var.a();
                        a.setPadding(am.M(5.0f), 0, am.M(12.0f), 0);
                        lf0 lf0Var2 = new lf0(b15Var.getContext());
                        lf0Var2.getImageReceiver().M(0);
                        TLRPC.Document document = x05Var2.c;
                        if (document != null) {
                            hashMap = hashMap3;
                            lf0Var2.k(vs5.b(document), "20_20_firstframe", vs5.c(gf4.x(document.thumbs, am.M(20.0f), false, null, false), document), "20_20", ur3.f(document, jwb.a7, 0.3f, null), document);
                            lf0Var = lf0Var2;
                        } else {
                            hashMap = hashMap3;
                            lf0Var = lf0Var2;
                        }
                        a.addView(lf0Var, b1f.t(20, 20, 16, 0, 0, 5, 0));
                        a.addView(b15Var.c(x05Var2.b), b1f.r(-2, -2, 16));
                        a.setOnClickListener(new sg3(b15Var, x05Var2, (byte) 22));
                        a.setOnLongClickListener(new v0(b15Var, x05Var2, (byte) 3));
                        a.setContentDescription(x05Var2.b);
                    } else {
                        hashMap = hashMap3;
                        String str5 = (String) obj9;
                        a = b15Var.a();
                        a.addView(b15Var.c(str5), b1f.r(-2, -2, 16));
                        a.setOnClickListener(new sg3(b15Var, str5, (byte) 21));
                        a.setOnLongClickListener(new v0(b15Var, str5, (byte) 2));
                        a.setContentDescription(str5);
                    }
                    a.setTag(str4);
                    r1.addView(a, Math.min(i10, r1.getChildCount()));
                    if (z2) {
                        a.setAlpha(0.0f);
                        a.setScaleX(0.7f);
                        a.setScaleY(0.7f);
                        a.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(60L).setDuration(220L).setInterpolator((r63) r1.d).start();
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
            b15Var.r = z2;
            hasFocus = !arrayList5.isEmpty();
        } else {
            b15Var = b15Var3;
            b = 1;
        }
        if (hasFocus == this.A) {
            return;
        }
        this.A = hasFocus;
        b15Var.animate().cancel();
        if (hasFocus) {
            this.f.a.A0();
            b15Var.setVisibility(0);
            b15Var.setAlpha(0.0f);
            b15Var.setPivotY(0.0f);
            b15Var.setPivotX(b15Var.getWidth() / 2.0f);
            b15Var.setScaleX(0.96f);
            b15Var.setScaleY(0.96f);
            b15Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(r63.h).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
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
                            q05Var.f.a.A0();
                            return;
                        default:
                            q05Var.f.a.A0();
                            return;
                    }
                }
            }).withEndAction(null).start();
            return;
        }
        final byte b2 = b;
        b15Var.animate().alpha(0.0f).scaleX(0.97f).scaleY(0.97f).setDuration(150L).setInterpolator(r63.g).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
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
                        q05Var.f.a.A0();
                        return;
                    default:
                        q05Var.f.a.A0();
                        return;
                }
            }
        }).withEndAction(new h05(this, (byte) 4)).start();
    }
}
