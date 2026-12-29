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
public final class n25 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public ValueAnimator F;
    public zia G;
    public i51 H;
    public m65 I;
    public final int a;
    public final hn9 b;
    public final di0 c;
    public final ule d;
    public final int e;
    public final v87 f;
    public final FrameLayout g;
    public final j25 h;
    public final x25 i;
    public final LinearLayout j;
    public final TextView k;
    public final TextView l;
    public final EditTextBoldCursor m;
    public final TextView n;
    public final ImageView o;
    public final ImageView p;
    public int q;
    public final zia r;
    public final zia s;
    public final zia t;
    public final zia u;
    public final zia v;
    public final l25 w;
    public final mq4 x;
    public String z;
    public String y = "";
    public boolean E = true;
    public final d25 J = new d25(this, (byte) 5);

    public n25(hn9 hn9Var, di0 di0Var, ule uleVar, v87 v87Var) {
        be3 be3Var = new be3(this, (byte) 9);
        this.b = hn9Var;
        this.c = di0Var;
        this.d = uleVar;
        int currentAccount = hn9Var.getCurrentAccount();
        this.e = currentAccount;
        this.f = v87Var;
        Activity parentActivity = hn9Var.getParentActivity();
        nn0 m = awg.m(uleVar);
        int ceil = (int) Math.ceil(Math.abs(m.r) + (m.n * 3.5f));
        this.a = ceil;
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        int M = nm.M(6.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setMinimumWidth(nm.M(58.0f));
        in0 c = di0Var.d.c(frameLayout, awg.m(uleVar), false);
        c.s(nm.M(23.0f));
        c.r(M);
        frameLayout.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.j = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(nm.M(15.0f), 0, nm.M(15.0f), 0);
        this.k = b(parentActivity, 2131232791);
        this.l = b(parentActivity, 2131231968);
        linearLayout.addView(this.k, euh.r(-2, -2, 5));
        linearLayout.addView(this.l, euh.t(-2, -2, 5, 0, 1, 0, 0));
        frameLayout.addView(linearLayout, euh.c(-1.0f, -2));
        u0i.b(frameLayout, 0.04f, 1.5f);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final n25 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                n25 n25Var = this.b;
                switch (b) {
                    case 0:
                        hn9 hn9Var2 = n25Var.b;
                        pva simpleMenuOverlay = hn9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) n25Var.r.b).isAttachedToWindow()) {
                            h16 K = h16.K(hn9Var2, (LinearLayout) n25Var.r.b);
                            final hn9 hn9Var3 = (hn9) n25Var.f.b;
                            xm9 xm9Var = hn9Var3.d;
                            wm9 wm9Var = xm9Var.s;
                            wm9 wm9Var2 = wm9.b;
                            wm9[] wm9VarArr = {wm9.d, wm9Var2, wm9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                wm9 wm9Var3 = wm9VarArr[i2];
                                int i3 = i;
                                if (wm9Var != wm9Var3 && (wm9Var3 != wm9Var2 || wm9Var != wm9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new n99(hn9Var3, wm9Var3, (byte) 26), fj6.M0(wm9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((xm9Var.f() ? 1 : 0) + (xm9Var.g() ? 1 : 0) + (xm9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                a8[] a8VarArr = new a8[4];
                                final e49 e49Var = new e49(hn9Var3, K, a8VarArr, (byte) 7);
                                if (xm9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r3;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749301, null), xm9Var.v);
                                    a8VarArr[b4] = K.B();
                                }
                                if (xm9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r3;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749303, null), xm9Var.u);
                                    a8VarArr[1] = K.B();
                                }
                                if (xm9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749300, null), xm9Var.w);
                                    a8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                i51 i51Var = n25Var.H;
                                if (i51Var == null) {
                                    i51Var = new i51(n25Var, (LinearLayout) n25Var.r.b, simpleMenuOverlay);
                                    n25Var.H = i51Var;
                                }
                                K.p = new sy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(i51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        n25Var.c(n25Var.s, 1);
                        return;
                    case 2:
                        n25Var.c(n25Var.t, 2);
                        return;
                    case 3:
                        n25Var.c(n25Var.u, 3);
                        return;
                    case 4:
                        n25Var.c(n25Var.v, 4);
                        return;
                    case 5:
                        ule uleVar2 = n25Var.d;
                        FrameLayout frameLayout2 = n25Var.g;
                        hn9 hn9Var4 = n25Var.b;
                        if (!n25Var.m.hasFocus()) {
                            h16 K2 = h16.K(hn9Var4, frameLayout2);
                            K2.b(2131231662, fj6.M0(2131749606, null), new d25(n25Var, (byte) 2), false);
                            K2.b(2131232513, fj6.M0(2131749607, null), new d25(n25Var, (byte) 3), false);
                            m65 m65Var = n25Var.I;
                            if (m65Var == null) {
                                m65Var = new m65(n25Var.c, new m25(awg.m(uleVar2)), uleVar2, nm.M(6.0f));
                                n25Var.I = m65Var;
                            }
                            if (!m65Var.e(frameLayout2, n25Var.j, hn9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        n25Var.j();
                        n25Var.g();
                        nm.x1(n25Var.m);
                        ((hn9) n25Var.f.b).i0();
                        return;
                    default:
                        int length = n25Var.m.length();
                        EditTextBoldCursor editTextBoldCursor = n25Var.m;
                        if (length > 0) {
                            editTextBoldCursor.setText("");
                            return;
                        }
                        nm.x1(editTextBoldCursor);
                        n25Var.g();
                        return;
                }
            }
        });
        this.g = frameLayout;
        j25 j25Var = new j25(this, parentActivity, ceil);
        kn0 kn0Var = di0Var.c;
        in0 c2 = kn0Var.c(j25Var, awg.m(uleVar), false);
        c2.s(nm.M(18.0f));
        c2.r(ceil);
        j25Var.setBackground(c2);
        j25Var.setOrientation(1);
        j25Var.setPadding(nm.M(7.0f) + ceil, nm.M(4.0f) + ceil, ceil, nm.M(7.0f) + ceil);
        j25Var.setClickable(true);
        FrameLayout frameLayout2 = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        this.p = imageView;
        imageView.setImageResource(2131232536);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        frameLayout2.addView(imageView, euh.d(24, 24.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        this.m = editTextBoldCursor;
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setHint(fj6.M0(2131749604, null));
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorSize(nm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new i25(this, (byte) 0));
        editTextBoldCursor.setOnEditorActionListener(new s6(this, (byte) 13));
        editTextBoldCursor.setOnFocusChangeListener(new h25(this, editTextBoldCursor, (byte) 0));
        frameLayout2.addView(editTextBoldCursor, euh.d(-1, -1.0f, 119, 37.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        this.n.setTypeface(nm.o());
        this.n.setGravity(17);
        this.n.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        this.n.setText(fj6.M0(2131752024, null));
        this.n.setVisibility(8);
        u0i.a(this.n);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final n25 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                n25 n25Var = this.b;
                switch (b) {
                    case 0:
                        hn9 hn9Var2 = n25Var.b;
                        pva simpleMenuOverlay = hn9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) n25Var.r.b).isAttachedToWindow()) {
                            h16 K = h16.K(hn9Var2, (LinearLayout) n25Var.r.b);
                            final hn9 hn9Var3 = (hn9) n25Var.f.b;
                            xm9 xm9Var = hn9Var3.d;
                            wm9 wm9Var = xm9Var.s;
                            wm9 wm9Var2 = wm9.b;
                            wm9[] wm9VarArr = {wm9.d, wm9Var2, wm9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                wm9 wm9Var3 = wm9VarArr[i2];
                                int i3 = i;
                                if (wm9Var != wm9Var3 && (wm9Var3 != wm9Var2 || wm9Var != wm9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new n99(hn9Var3, wm9Var3, (byte) 26), fj6.M0(wm9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((xm9Var.f() ? 1 : 0) + (xm9Var.g() ? 1 : 0) + (xm9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                a8[] a8VarArr = new a8[4];
                                final e49 e49Var = new e49(hn9Var3, K, a8VarArr, (byte) 7);
                                if (xm9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749301, null), xm9Var.v);
                                    a8VarArr[b4] = K.B();
                                }
                                if (xm9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749303, null), xm9Var.u);
                                    a8VarArr[1] = K.B();
                                }
                                if (xm9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749300, null), xm9Var.w);
                                    a8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                i51 i51Var = n25Var.H;
                                if (i51Var == null) {
                                    i51Var = new i51(n25Var, (LinearLayout) n25Var.r.b, simpleMenuOverlay);
                                    n25Var.H = i51Var;
                                }
                                K.p = new sy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(i51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        n25Var.c(n25Var.s, 1);
                        return;
                    case 2:
                        n25Var.c(n25Var.t, 2);
                        return;
                    case 3:
                        n25Var.c(n25Var.u, 3);
                        return;
                    case 4:
                        n25Var.c(n25Var.v, 4);
                        return;
                    case 5:
                        ule uleVar2 = n25Var.d;
                        FrameLayout frameLayout22 = n25Var.g;
                        hn9 hn9Var4 = n25Var.b;
                        if (!n25Var.m.hasFocus()) {
                            h16 K2 = h16.K(hn9Var4, frameLayout22);
                            K2.b(2131231662, fj6.M0(2131749606, null), new d25(n25Var, (byte) 2), false);
                            K2.b(2131232513, fj6.M0(2131749607, null), new d25(n25Var, (byte) 3), false);
                            m65 m65Var = n25Var.I;
                            if (m65Var == null) {
                                m65Var = new m65(n25Var.c, new m25(awg.m(uleVar2)), uleVar2, nm.M(6.0f));
                                n25Var.I = m65Var;
                            }
                            if (!m65Var.e(frameLayout22, n25Var.j, hn9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        n25Var.j();
                        n25Var.g();
                        nm.x1(n25Var.m);
                        ((hn9) n25Var.f.b).i0();
                        return;
                    default:
                        int length = n25Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = n25Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        nm.x1(editTextBoldCursor2);
                        n25Var.g();
                        return;
                }
            }
        });
        frameLayout2.addView(this.n, euh.d(-2, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        ImageView imageView2 = new ImageView(parentActivity);
        this.o = imageView2;
        imageView2.setScaleType(scaleType);
        d7 d7Var = new d7(this);
        d7Var.f = nm.M(6.0f);
        this.o.setImageDrawable(d7Var);
        this.o.setPadding(nm.M(18.66f), 0, nm.M(6.0f), 0);
        this.o.setContentDescription(fj6.M0(2131752022, null));
        this.o.setVisibility(8);
        this.o.setOnClickListener(new View.OnClickListener(this) {
            public final n25 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                n25 n25Var = this.b;
                switch (b) {
                    case 0:
                        hn9 hn9Var2 = n25Var.b;
                        pva simpleMenuOverlay = hn9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) n25Var.r.b).isAttachedToWindow()) {
                            h16 K = h16.K(hn9Var2, (LinearLayout) n25Var.r.b);
                            final hn9 hn9Var3 = (hn9) n25Var.f.b;
                            xm9 xm9Var = hn9Var3.d;
                            wm9 wm9Var = xm9Var.s;
                            wm9 wm9Var2 = wm9.b;
                            wm9[] wm9VarArr = {wm9.d, wm9Var2, wm9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                wm9 wm9Var3 = wm9VarArr[i2];
                                int i3 = i;
                                if (wm9Var != wm9Var3 && (wm9Var3 != wm9Var2 || wm9Var != wm9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new n99(hn9Var3, wm9Var3, (byte) 26), fj6.M0(wm9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((xm9Var.f() ? 1 : 0) + (xm9Var.g() ? 1 : 0) + (xm9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                a8[] a8VarArr = new a8[4];
                                final e49 e49Var = new e49(hn9Var3, K, a8VarArr, (byte) 7);
                                if (xm9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749301, null), xm9Var.v);
                                    a8VarArr[b4] = K.B();
                                }
                                if (xm9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749303, null), xm9Var.u);
                                    a8VarArr[1] = K.B();
                                }
                                if (xm9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749300, null), xm9Var.w);
                                    a8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                i51 i51Var = n25Var.H;
                                if (i51Var == null) {
                                    i51Var = new i51(n25Var, (LinearLayout) n25Var.r.b, simpleMenuOverlay);
                                    n25Var.H = i51Var;
                                }
                                K.p = new sy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(i51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        n25Var.c(n25Var.s, 1);
                        return;
                    case 2:
                        n25Var.c(n25Var.t, 2);
                        return;
                    case 3:
                        n25Var.c(n25Var.u, 3);
                        return;
                    case 4:
                        n25Var.c(n25Var.v, 4);
                        return;
                    case 5:
                        ule uleVar2 = n25Var.d;
                        FrameLayout frameLayout22 = n25Var.g;
                        hn9 hn9Var4 = n25Var.b;
                        if (!n25Var.m.hasFocus()) {
                            h16 K2 = h16.K(hn9Var4, frameLayout22);
                            K2.b(2131231662, fj6.M0(2131749606, null), new d25(n25Var, (byte) 2), false);
                            K2.b(2131232513, fj6.M0(2131749607, null), new d25(n25Var, (byte) 3), false);
                            m65 m65Var = n25Var.I;
                            if (m65Var == null) {
                                m65Var = new m65(n25Var.c, new m25(awg.m(uleVar2)), uleVar2, nm.M(6.0f));
                                n25Var.I = m65Var;
                            }
                            if (!m65Var.e(frameLayout22, n25Var.j, hn9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        n25Var.j();
                        n25Var.g();
                        nm.x1(n25Var.m);
                        ((hn9) n25Var.f.b).i0();
                        return;
                    default:
                        int length = n25Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = n25Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        nm.x1(editTextBoldCursor2);
                        n25Var.g();
                        return;
                }
            }
        });
        frameLayout2.addView(this.o, euh.e(54, 40, 21));
        frameLayout2.setOnClickListener(new j(editTextBoldCursor, (byte) 1));
        j25Var.addView(frameLayout2, euh.o(-1, 40));
        FrameLayout frameLayout3 = new FrameLayout(parentActivity);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(parentActivity);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        LinearLayout m2 = sh4.m(parentActivity, 0);
        this.r = e(parentActivity, 2131231963, fj6.M0(2131745670, null), false);
        this.s = e(parentActivity, 0, fj6.M0(2131749894, null), true);
        this.t = e(parentActivity, 0, fj6.M0(2131749890, null), true);
        this.u = e(parentActivity, 0, fj6.M0(2131749898, null), true);
        this.v = e(parentActivity, 0, fj6.M0(2131749886, null), true);
        ((LinearLayout) this.r.b).setOnClickListener(new View.OnClickListener(this) {
            public final n25 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                n25 n25Var = this.b;
                switch (b) {
                    case 0:
                        hn9 hn9Var2 = n25Var.b;
                        pva simpleMenuOverlay = hn9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) n25Var.r.b).isAttachedToWindow()) {
                            h16 K = h16.K(hn9Var2, (LinearLayout) n25Var.r.b);
                            final hn9 hn9Var3 = (hn9) n25Var.f.b;
                            xm9 xm9Var = hn9Var3.d;
                            wm9 wm9Var = xm9Var.s;
                            wm9 wm9Var2 = wm9.b;
                            wm9[] wm9VarArr = {wm9.d, wm9Var2, wm9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                wm9 wm9Var3 = wm9VarArr[i2];
                                int i3 = i;
                                if (wm9Var != wm9Var3 && (wm9Var3 != wm9Var2 || wm9Var != wm9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new n99(hn9Var3, wm9Var3, (byte) 26), fj6.M0(wm9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((xm9Var.f() ? 1 : 0) + (xm9Var.g() ? 1 : 0) + (xm9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                a8[] a8VarArr = new a8[4];
                                final e49 e49Var = new e49(hn9Var3, K, a8VarArr, (byte) 7);
                                if (xm9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749301, null), xm9Var.v);
                                    a8VarArr[b4] = K.B();
                                }
                                if (xm9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749303, null), xm9Var.u);
                                    a8VarArr[1] = K.B();
                                }
                                if (xm9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749300, null), xm9Var.w);
                                    a8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                i51 i51Var = n25Var.H;
                                if (i51Var == null) {
                                    i51Var = new i51(n25Var, (LinearLayout) n25Var.r.b, simpleMenuOverlay);
                                    n25Var.H = i51Var;
                                }
                                K.p = new sy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(i51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        n25Var.c(n25Var.s, 1);
                        return;
                    case 2:
                        n25Var.c(n25Var.t, 2);
                        return;
                    case 3:
                        n25Var.c(n25Var.u, 3);
                        return;
                    case 4:
                        n25Var.c(n25Var.v, 4);
                        return;
                    case 5:
                        ule uleVar2 = n25Var.d;
                        FrameLayout frameLayout22 = n25Var.g;
                        hn9 hn9Var4 = n25Var.b;
                        if (!n25Var.m.hasFocus()) {
                            h16 K2 = h16.K(hn9Var4, frameLayout22);
                            K2.b(2131231662, fj6.M0(2131749606, null), new d25(n25Var, (byte) 2), false);
                            K2.b(2131232513, fj6.M0(2131749607, null), new d25(n25Var, (byte) 3), false);
                            m65 m65Var = n25Var.I;
                            if (m65Var == null) {
                                m65Var = new m65(n25Var.c, new m25(awg.m(uleVar2)), uleVar2, nm.M(6.0f));
                                n25Var.I = m65Var;
                            }
                            if (!m65Var.e(frameLayout22, n25Var.j, hn9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        n25Var.j();
                        n25Var.g();
                        nm.x1(n25Var.m);
                        ((hn9) n25Var.f.b).i0();
                        return;
                    default:
                        int length = n25Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = n25Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        nm.x1(editTextBoldCursor2);
                        n25Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.s.b).setOnClickListener(new View.OnClickListener(this) {
            public final n25 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                n25 n25Var = this.b;
                switch (b) {
                    case 0:
                        hn9 hn9Var2 = n25Var.b;
                        pva simpleMenuOverlay = hn9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) n25Var.r.b).isAttachedToWindow()) {
                            h16 K = h16.K(hn9Var2, (LinearLayout) n25Var.r.b);
                            final hn9 hn9Var3 = (hn9) n25Var.f.b;
                            xm9 xm9Var = hn9Var3.d;
                            wm9 wm9Var = xm9Var.s;
                            wm9 wm9Var2 = wm9.b;
                            wm9[] wm9VarArr = {wm9.d, wm9Var2, wm9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                wm9 wm9Var3 = wm9VarArr[i2];
                                int i3 = i;
                                if (wm9Var != wm9Var3 && (wm9Var3 != wm9Var2 || wm9Var != wm9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new n99(hn9Var3, wm9Var3, (byte) 26), fj6.M0(wm9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((xm9Var.f() ? 1 : 0) + (xm9Var.g() ? 1 : 0) + (xm9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                a8[] a8VarArr = new a8[4];
                                final e49 e49Var = new e49(hn9Var3, K, a8VarArr, (byte) 7);
                                if (xm9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749301, null), xm9Var.v);
                                    a8VarArr[b4] = K.B();
                                }
                                if (xm9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749303, null), xm9Var.u);
                                    a8VarArr[1] = K.B();
                                }
                                if (xm9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749300, null), xm9Var.w);
                                    a8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                i51 i51Var = n25Var.H;
                                if (i51Var == null) {
                                    i51Var = new i51(n25Var, (LinearLayout) n25Var.r.b, simpleMenuOverlay);
                                    n25Var.H = i51Var;
                                }
                                K.p = new sy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(i51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        n25Var.c(n25Var.s, 1);
                        return;
                    case 2:
                        n25Var.c(n25Var.t, 2);
                        return;
                    case 3:
                        n25Var.c(n25Var.u, 3);
                        return;
                    case 4:
                        n25Var.c(n25Var.v, 4);
                        return;
                    case 5:
                        ule uleVar2 = n25Var.d;
                        FrameLayout frameLayout22 = n25Var.g;
                        hn9 hn9Var4 = n25Var.b;
                        if (!n25Var.m.hasFocus()) {
                            h16 K2 = h16.K(hn9Var4, frameLayout22);
                            K2.b(2131231662, fj6.M0(2131749606, null), new d25(n25Var, (byte) 2), false);
                            K2.b(2131232513, fj6.M0(2131749607, null), new d25(n25Var, (byte) 3), false);
                            m65 m65Var = n25Var.I;
                            if (m65Var == null) {
                                m65Var = new m65(n25Var.c, new m25(awg.m(uleVar2)), uleVar2, nm.M(6.0f));
                                n25Var.I = m65Var;
                            }
                            if (!m65Var.e(frameLayout22, n25Var.j, hn9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        n25Var.j();
                        n25Var.g();
                        nm.x1(n25Var.m);
                        ((hn9) n25Var.f.b).i0();
                        return;
                    default:
                        int length = n25Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = n25Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        nm.x1(editTextBoldCursor2);
                        n25Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.t.b).setOnClickListener(new View.OnClickListener(this) {
            public final n25 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                n25 n25Var = this.b;
                switch (b) {
                    case 0:
                        hn9 hn9Var2 = n25Var.b;
                        pva simpleMenuOverlay = hn9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) n25Var.r.b).isAttachedToWindow()) {
                            h16 K = h16.K(hn9Var2, (LinearLayout) n25Var.r.b);
                            final hn9 hn9Var3 = (hn9) n25Var.f.b;
                            xm9 xm9Var = hn9Var3.d;
                            wm9 wm9Var = xm9Var.s;
                            wm9 wm9Var2 = wm9.b;
                            wm9[] wm9VarArr = {wm9.d, wm9Var2, wm9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                wm9 wm9Var3 = wm9VarArr[i2];
                                int i3 = i;
                                if (wm9Var != wm9Var3 && (wm9Var3 != wm9Var2 || wm9Var != wm9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new n99(hn9Var3, wm9Var3, (byte) 26), fj6.M0(wm9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((xm9Var.f() ? 1 : 0) + (xm9Var.g() ? 1 : 0) + (xm9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                a8[] a8VarArr = new a8[4];
                                final e49 e49Var = new e49(hn9Var3, K, a8VarArr, (byte) 7);
                                if (xm9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749301, null), xm9Var.v);
                                    a8VarArr[b4] = K.B();
                                }
                                if (xm9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749303, null), xm9Var.u);
                                    a8VarArr[1] = K.B();
                                }
                                if (xm9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749300, null), xm9Var.w);
                                    a8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                i51 i51Var = n25Var.H;
                                if (i51Var == null) {
                                    i51Var = new i51(n25Var, (LinearLayout) n25Var.r.b, simpleMenuOverlay);
                                    n25Var.H = i51Var;
                                }
                                K.p = new sy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(i51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        n25Var.c(n25Var.s, 1);
                        return;
                    case 2:
                        n25Var.c(n25Var.t, 2);
                        return;
                    case 3:
                        n25Var.c(n25Var.u, 3);
                        return;
                    case 4:
                        n25Var.c(n25Var.v, 4);
                        return;
                    case 5:
                        ule uleVar2 = n25Var.d;
                        FrameLayout frameLayout22 = n25Var.g;
                        hn9 hn9Var4 = n25Var.b;
                        if (!n25Var.m.hasFocus()) {
                            h16 K2 = h16.K(hn9Var4, frameLayout22);
                            K2.b(2131231662, fj6.M0(2131749606, null), new d25(n25Var, (byte) 2), false);
                            K2.b(2131232513, fj6.M0(2131749607, null), new d25(n25Var, (byte) 3), false);
                            m65 m65Var = n25Var.I;
                            if (m65Var == null) {
                                m65Var = new m65(n25Var.c, new m25(awg.m(uleVar2)), uleVar2, nm.M(6.0f));
                                n25Var.I = m65Var;
                            }
                            if (!m65Var.e(frameLayout22, n25Var.j, hn9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        n25Var.j();
                        n25Var.g();
                        nm.x1(n25Var.m);
                        ((hn9) n25Var.f.b).i0();
                        return;
                    default:
                        int length = n25Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = n25Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        nm.x1(editTextBoldCursor2);
                        n25Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.u.b).setOnClickListener(new View.OnClickListener(this) {
            public final n25 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                n25 n25Var = this.b;
                switch (b) {
                    case 0:
                        hn9 hn9Var2 = n25Var.b;
                        pva simpleMenuOverlay = hn9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) n25Var.r.b).isAttachedToWindow()) {
                            h16 K = h16.K(hn9Var2, (LinearLayout) n25Var.r.b);
                            final hn9 hn9Var3 = (hn9) n25Var.f.b;
                            xm9 xm9Var = hn9Var3.d;
                            wm9 wm9Var = xm9Var.s;
                            wm9 wm9Var2 = wm9.b;
                            wm9[] wm9VarArr = {wm9.d, wm9Var2, wm9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                wm9 wm9Var3 = wm9VarArr[i2];
                                int i3 = i;
                                if (wm9Var != wm9Var3 && (wm9Var3 != wm9Var2 || wm9Var != wm9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new n99(hn9Var3, wm9Var3, (byte) 26), fj6.M0(wm9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((xm9Var.f() ? 1 : 0) + (xm9Var.g() ? 1 : 0) + (xm9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                a8[] a8VarArr = new a8[4];
                                final e49 e49Var = new e49(hn9Var3, K, a8VarArr, (byte) 7);
                                if (xm9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749301, null), xm9Var.v);
                                    a8VarArr[b4] = K.B();
                                }
                                if (xm9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749303, null), xm9Var.u);
                                    a8VarArr[1] = K.B();
                                }
                                if (xm9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749300, null), xm9Var.w);
                                    a8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                i51 i51Var = n25Var.H;
                                if (i51Var == null) {
                                    i51Var = new i51(n25Var, (LinearLayout) n25Var.r.b, simpleMenuOverlay);
                                    n25Var.H = i51Var;
                                }
                                K.p = new sy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(i51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        n25Var.c(n25Var.s, 1);
                        return;
                    case 2:
                        n25Var.c(n25Var.t, 2);
                        return;
                    case 3:
                        n25Var.c(n25Var.u, 3);
                        return;
                    case 4:
                        n25Var.c(n25Var.v, 4);
                        return;
                    case 5:
                        ule uleVar2 = n25Var.d;
                        FrameLayout frameLayout22 = n25Var.g;
                        hn9 hn9Var4 = n25Var.b;
                        if (!n25Var.m.hasFocus()) {
                            h16 K2 = h16.K(hn9Var4, frameLayout22);
                            K2.b(2131231662, fj6.M0(2131749606, null), new d25(n25Var, (byte) 2), false);
                            K2.b(2131232513, fj6.M0(2131749607, null), new d25(n25Var, (byte) 3), false);
                            m65 m65Var = n25Var.I;
                            if (m65Var == null) {
                                m65Var = new m65(n25Var.c, new m25(awg.m(uleVar2)), uleVar2, nm.M(6.0f));
                                n25Var.I = m65Var;
                            }
                            if (!m65Var.e(frameLayout22, n25Var.j, hn9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        n25Var.j();
                        n25Var.g();
                        nm.x1(n25Var.m);
                        ((hn9) n25Var.f.b).i0();
                        return;
                    default:
                        int length = n25Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = n25Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        nm.x1(editTextBoldCursor2);
                        n25Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.v.b).setOnClickListener(new View.OnClickListener(this) {
            public final n25 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                n25 n25Var = this.b;
                switch (b) {
                    case 0:
                        hn9 hn9Var2 = n25Var.b;
                        pva simpleMenuOverlay = hn9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) n25Var.r.b).isAttachedToWindow()) {
                            h16 K = h16.K(hn9Var2, (LinearLayout) n25Var.r.b);
                            final hn9 hn9Var3 = (hn9) n25Var.f.b;
                            xm9 xm9Var = hn9Var3.d;
                            wm9 wm9Var = xm9Var.s;
                            wm9 wm9Var2 = wm9.b;
                            wm9[] wm9VarArr = {wm9.d, wm9Var2, wm9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                wm9 wm9Var3 = wm9VarArr[i2];
                                int i3 = i;
                                if (wm9Var != wm9Var3 && (wm9Var3 != wm9Var2 || wm9Var != wm9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new n99(hn9Var3, wm9Var3, (byte) 26), fj6.M0(wm9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((xm9Var.f() ? 1 : 0) + (xm9Var.g() ? 1 : 0) + (xm9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                a8[] a8VarArr = new a8[4];
                                final e49 e49Var = new e49(hn9Var3, K, a8VarArr, (byte) 7);
                                if (xm9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749301, null), xm9Var.v);
                                    a8VarArr[b4] = K.B();
                                }
                                if (xm9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749303, null), xm9Var.u);
                                    a8VarArr[1] = K.B();
                                }
                                if (xm9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            e49 e49Var2 = e49Var;
                                            hn9 hn9Var4 = hn9Var3;
                                            switch (b5) {
                                                case 0:
                                                    xm9 xm9Var2 = hn9Var4.d;
                                                    xm9Var2.v(xm9Var2.u, !xm9Var2.v, xm9Var2.w);
                                                    e49Var2.run();
                                                    return;
                                                case 1:
                                                    xm9 xm9Var3 = hn9Var4.d;
                                                    xm9Var3.v(!xm9Var3.u, xm9Var3.v, xm9Var3.w);
                                                    e49Var2.run();
                                                    return;
                                                default:
                                                    xm9 xm9Var4 = hn9Var4.d;
                                                    xm9Var4.v(xm9Var4.u, xm9Var4.v, !xm9Var4.w);
                                                    e49Var2.run();
                                                    return;
                                            }
                                        }
                                    }, fj6.M0(2131749300, null), xm9Var.w);
                                    a8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                i51 i51Var = n25Var.H;
                                if (i51Var == null) {
                                    i51Var = new i51(n25Var, (LinearLayout) n25Var.r.b, simpleMenuOverlay);
                                    n25Var.H = i51Var;
                                }
                                K.p = new sy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(i51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        n25Var.c(n25Var.s, 1);
                        return;
                    case 2:
                        n25Var.c(n25Var.t, 2);
                        return;
                    case 3:
                        n25Var.c(n25Var.u, 3);
                        return;
                    case 4:
                        n25Var.c(n25Var.v, 4);
                        return;
                    case 5:
                        ule uleVar2 = n25Var.d;
                        FrameLayout frameLayout22 = n25Var.g;
                        hn9 hn9Var4 = n25Var.b;
                        if (!n25Var.m.hasFocus()) {
                            h16 K2 = h16.K(hn9Var4, frameLayout22);
                            K2.b(2131231662, fj6.M0(2131749606, null), new d25(n25Var, (byte) 2), false);
                            K2.b(2131232513, fj6.M0(2131749607, null), new d25(n25Var, (byte) 3), false);
                            m65 m65Var = n25Var.I;
                            if (m65Var == null) {
                                m65Var = new m65(n25Var.c, new m25(awg.m(uleVar2)), uleVar2, nm.M(6.0f));
                                n25Var.I = m65Var;
                            }
                            if (!m65Var.e(frameLayout22, n25Var.j, hn9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        n25Var.j();
                        n25Var.g();
                        nm.x1(n25Var.m);
                        ((hn9) n25Var.f.b).i0();
                        return;
                    default:
                        int length = n25Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = n25Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        nm.x1(editTextBoldCursor2);
                        n25Var.g();
                        return;
                }
            }
        });
        m2.addView((LinearLayout) this.r.b, euh.o(-2, 28));
        m2.addView((LinearLayout) this.s.b, euh.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        l25 l25Var = new l25(parentActivity, (LinearLayout) this.t.b);
        this.w = l25Var;
        m2.addView(l25Var, euh.o(-2, 28));
        m2.addView((LinearLayout) this.u.b, euh.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        m2.addView((LinearLayout) this.v.b, euh.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        horizontalScrollView.addView(m2, new FrameLayout.LayoutParams(-2, -1));
        frameLayout3.addView(horizontalScrollView, euh.c(28.0f, -1));
        horizontalScrollView.setHorizontalFadingEdgeEnabled(true);
        horizontalScrollView.setFadingEdgeLength(nm.M(32.0f));
        j25Var.addView(frameLayout3, euh.k(0.0f, 4.0f, 6.0f, 0.0f, -1, 28));
        this.h = j25Var;
        this.x = new mq4(currentAccount);
        x25 x25Var = new x25(parentActivity, uleVar, be3Var, kn0Var, ceil);
        this.i = x25Var;
        x25Var.setVisibility(8);
        Objects.requireNonNull(v87Var);
        x25Var.x = new al4(v87Var, (byte) 25);
        a();
        k();
    }

    public static TextView b(Context context, int i) {
        TextView k = y69.k(context, 1, 11.0f);
        k.setTypeface(nm.o());
        k.setIncludeFontPadding(false);
        k.setSingleLine();
        k.setGravity(21);
        Drawable mutate = context.getResources().getDrawable(i).mutate();
        mutate.setBounds(0, 0, nm.M(13.0f), nm.M(13.0f));
        k.setCompoundDrawables(mutate, null, null, null);
        k.setCompoundDrawablePadding(nm.M(2.0f));
        return k;
    }

    public static String d(String str, int i, String str2, String str3) {
        if (i <= 0) {
            return str;
        }
        if (i == 1 && str2 != null) {
            return str2;
        }
        return fj6.G(i, str3, new Object[0]);
    }

    public static zia e(Context context, int i, String str, boolean z) {
        float f;
        float f2;
        zia ziaVar = new zia((byte) 7, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        if (i != 0) {
            f = 9.0f;
        } else {
            f = 11.0f;
        }
        int M = nm.M(f);
        if (z) {
            f2 = 5.0f;
        } else {
            f2 = 10.0f;
        }
        linearLayout.setPadding(M, 0, nm.M(f2), 0);
        if (i != 0) {
            ImageView l = sh4.l(context, i);
            l.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(l, euh.t(16, 16, 16, 0, 0, 6, 0));
            ziaVar.c = l;
        }
        v25 v25Var = new v25(context);
        ziaVar.d = v25Var;
        v25Var.setTextSize(1, 14.0f);
        v25Var.setTypeface(nm.o());
        v25Var.setText(str);
        linearLayout.addView(v25Var, euh.r(-2, -2, 16));
        if (z) {
            ImageView imageView = new ImageView(context);
            k25 k25Var = new k25();
            ziaVar.e = k25Var;
            imageView.setImageDrawable(k25Var);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(imageView, euh.t(18, 18, 16, 0, 0, 0, 0));
        }
        ziaVar.b = linearLayout;
        u0i.b(linearLayout, 0.03f, 1.2f);
        return ziaVar;
    }

    public final void a() {
        int i = yle.A6;
        ule uleVar = this.d;
        int u0 = yle.u0(i, uleVar);
        int u02 = yle.u0(yle.s6, uleVar);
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
            editTextBoldCursor.setCursorColor(yle.u0(yle.xi, uleVar));
        }
        TextView textView3 = this.n;
        if (textView3 != null) {
            textView3.setTextColor(u0);
            textView3.setBackground(new LayerDrawable(new Drawable[]{yle.Z(nm.M(12.0f), yle.q1(0.06f, u0)), yle.W(yle.q1(0.1f, u0), nm.M(12.0f), nm.M(12.0f))}));
        }
        ImageView imageView2 = this.o;
        if (imageView2 != null) {
            this.q = u02;
            imageView2.setBackground(new InsetDrawable((Drawable) yle.d0(yle.q1(0.1f, u0), 1, -1), nm.M(18.66f), 0, nm.M(6.0f), 0));
            imageView2.invalidate();
        }
        zia[] ziaVarArr = {this.r, this.s, this.t, this.u, this.v};
        int i2 = 0;
        for (int i3 = 5; i2 < i3; i3 = 5) {
            zia ziaVar = ziaVarArr[i2];
            if (ziaVar != null) {
                ((LinearLayout) ziaVar.b).setBackground(new LayerDrawable(new Drawable[]{yle.Z(nm.M(14.0f), yle.q1(0.06f, u0)), yle.W(yle.q1(0.1f, u0), nm.M(14.0f), nm.M(14.0f))}));
                ImageView imageView3 = (ImageView) ziaVar.c;
                if (imageView3 != null) {
                    imageView3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ((v25) ziaVar.d).setTextColor(u0);
                k25 k25Var = (k25) ziaVar.e;
                if (k25Var != null) {
                    Paint paint = k25Var.a;
                    if (paint.getColor() != u0) {
                        paint.setColor(u0);
                        k25Var.invalidateSelf();
                    }
                }
            }
            i2++;
        }
        x25 x25Var = this.i;
        if (x25Var != null) {
            w25 w25Var = x25Var.n;
            int i4 = yle.A6;
            ule uleVar2 = x25Var.d;
            x25Var.e = yle.u0(i4, uleVar2);
            int u03 = yle.u0(yle.s6, uleVar2);
            x25Var.f = u03;
            x25Var.h.setTextColor(u03);
            for (int i5 = 0; i5 < w25Var.getChildCount(); i5++) {
                View childAt = w25Var.getChildAt(i5);
                if (childAt instanceof ViewGroup) {
                    childAt.setBackground(x25Var.b());
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                        if (viewGroup.getChildAt(i6) instanceof TextView) {
                            ((TextView) viewGroup.getChildAt(i6)).setTextColor(x25Var.e);
                        }
                    }
                }
            }
        }
    }

    public final void c(zia ziaVar, int i) {
        if (this.b.getParentActivity() == null) {
            return;
        }
        this.G = ziaVar;
        hn9 hn9Var = (hn9) this.f.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        hn9Var.v0(3);
                    }
                } else {
                    hn9Var.v0(2);
                }
            } else {
                hn9Var.x0();
            }
        } else {
            hn9Var.w0();
        }
        this.G = null;
    }

    public final void f() {
        String trim;
        nm.r(this.J);
        String str = this.y;
        if (str == null) {
            trim = "";
        } else {
            trim = str.trim();
        }
        hn9 hn9Var = (hn9) this.f.b;
        hn9Var.O = null;
        hn9Var.d.w(trim);
        hn9Var.E0();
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
        ArrayList arrayList = h7b.v(this.e, false).H;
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
                mq4 mq4Var = this.x;
                if (h != null) {
                    mq4Var.e(h.title);
                    mq4Var.a(h.id);
                    return;
                }
                mq4Var.getClass();
                String replace = trim.trim().replace('\n', ' ');
                if (!replace.isEmpty()) {
                    ArrayList d = mq4Var.d();
                    for (int size = d.size() - 1; size >= 0; size--) {
                        if (((String) d.get(size)).equalsIgnoreCase(replace)) {
                            d.remove(size);
                        }
                    }
                    d.add(0, replace);
                    while (d.size() > 10) {
                        sh4.v(1, d);
                    }
                    mq4Var.a.edit().putString("market_search_recent", TextUtils.join("\n", d)).apply();
                }
            }
        }
    }

    public final void j() {
        d25 d25Var = this.J;
        nm.r(d25Var);
        this.y = "";
        EditTextBoldCursor editTextBoldCursor = this.m;
        if (!editTextBoldCursor.getText().toString().equals(this.y)) {
            editTextBoldCursor.setText(this.y);
            nm.r(d25Var);
        }
    }

    public final void k() {
        String str;
        int i = this.e;
        h7b v = h7b.v(i, false);
        h7b v2 = h7b.v(i, true);
        if (!v.e) {
            str = "…";
        } else {
            str = fj6.E(v.m().amount, ',');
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
            this.n.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(i63.h).withEndAction(null).start();
            return;
        }
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(200L).setInterpolator(i63.h).withEndAction(new d25(this, (byte) 0)).start();
    }

    public final void m() {
        x25 x25Var;
        byte b;
        x25 x25Var2;
        HashMap hashMap;
        LinearLayout a;
        cg0 cg0Var;
        String lowerCase;
        TL_stars.StarGift starGift;
        EditTextBoldCursor editTextBoldCursor = this.m;
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean z = false;
        x25 x25Var3 = this.i;
        if (hasFocus) {
            boolean z2 = this.A;
            String obj = editTextBoldCursor.getText().toString();
            ArrayList arrayList = new ArrayList();
            mq4 mq4Var = this.x;
            mq4Var.getClass();
            ArrayList arrayList2 = new ArrayList(mq4Var.b().entrySet());
            Collections.sort(arrayList2, new b23((byte) 24));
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
                    ?? r15 = h7b.v(this.e, z).H;
                    int size3 = r15.size();
                    int i4 = z;
                    while (true) {
                        if (i4 < size3) {
                            Object obj4 = r15.get(i4);
                            int i5 = i4 + 1;
                            starGift = (TL_stars.StarGift) obj4;
                            x25Var2 = x25Var3;
                            if (starGift != null && starGift.id == longValue) {
                                break;
                            }
                            x25Var3 = x25Var2;
                            i4 = i5;
                        } else {
                            x25Var2 = x25Var3;
                            starGift = null;
                            break;
                        }
                    }
                    if (starGift != null) {
                        i2++;
                        if (i2 > 3) {
                            break;
                        } else if (bqh.b(starGift.title, obj)) {
                            ?? obj5 = new Object();
                            obj5.a = starGift.id;
                            obj5.b = starGift.title;
                            obj5.c = starGift.getDocument();
                            arrayList.add(obj5);
                        }
                    }
                    x25Var3 = x25Var2;
                    z = false;
                } else {
                    x25Var2 = x25Var3;
                    break;
                }
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList d = mq4Var.d();
            int size4 = d.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj6 = d.get(i6);
                i6++;
                String str = (String) obj6;
                if (h(str) == null && bqh.b(str, obj)) {
                    arrayList4.add(str);
                }
            }
            x25Var = x25Var2;
            ?? r1 = x25Var.n;
            ArrayList arrayList5 = new ArrayList();
            HashMap hashMap2 = new HashMap();
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj7 = arrayList.get(i7);
                i7++;
                u25 u25Var = (u25) obj7;
                if (arrayList5.size() >= 10) {
                    break;
                }
                String str2 = "c" + u25Var.a;
                arrayList5.add(str2);
                hashMap2.put(str2, u25Var);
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
                        view.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setStartDelay(0L).setDuration(140L).setInterpolator(i63.i).withEndAction(new nj4(r1, view, (byte) 22)).start();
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
                    if (obj9 instanceof u25) {
                        u25 u25Var2 = (u25) obj9;
                        a = x25Var.a();
                        a.setPadding(nm.M(5.0f), 0, nm.M(12.0f), 0);
                        cg0 cg0Var2 = new cg0(x25Var.getContext());
                        cg0Var2.getImageReceiver().L(0);
                        TLRPC.Document document = u25Var2.c;
                        if (document != null) {
                            hashMap = hashMap3;
                            cg0Var2.k(au5.b(document), "20_20_firstframe", au5.c(pg4.y(document.thumbs, nm.M(20.0f), false, null, false), document), "20_20", bt3.f(document, yle.U6, 0.3f, null), document);
                            cg0Var = cg0Var2;
                        } else {
                            hashMap = hashMap3;
                            cg0Var = cg0Var2;
                        }
                        a.addView(cg0Var, euh.t(20, 20, 16, 0, 0, 5, 0));
                        a.addView(x25Var.c(u25Var2.b), euh.r(-2, -2, 16));
                        a.setOnClickListener(new vh3(x25Var, u25Var2, (byte) 22));
                        a.setOnLongClickListener(new u0(x25Var, u25Var2, (byte) 3));
                        a.setContentDescription(u25Var2.b);
                    } else {
                        hashMap = hashMap3;
                        String str5 = (String) obj9;
                        a = x25Var.a();
                        a.addView(x25Var.c(str5), euh.r(-2, -2, 16));
                        a.setOnClickListener(new vh3(x25Var, str5, (byte) 21));
                        a.setOnLongClickListener(new u0(x25Var, str5, (byte) 2));
                        a.setContentDescription(str5);
                    }
                    a.setTag(str4);
                    r1.addView(a, Math.min(i10, r1.getChildCount()));
                    if (z2) {
                        a.setAlpha(0.0f);
                        a.setScaleX(0.7f);
                        a.setScaleY(0.7f);
                        a.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(60L).setDuration(220L).setInterpolator((i63) r1.d).start();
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
            x25Var.r = z2;
            hasFocus = !arrayList5.isEmpty();
        } else {
            x25Var = x25Var3;
            b = 1;
        }
        if (hasFocus == this.A) {
            return;
        }
        this.A = hasFocus;
        x25Var.animate().cancel();
        if (hasFocus) {
            ((hn9) this.f.b).C0();
            x25Var.setVisibility(0);
            x25Var.setAlpha(0.0f);
            x25Var.setPivotY(0.0f);
            x25Var.setPivotX(x25Var.getWidth() / 2.0f);
            x25Var.setScaleX(0.96f);
            x25Var.setScaleY(0.96f);
            x25Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(i63.h).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final n25 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b2 = r2;
                    n25 n25Var = this.b;
                    switch (b2) {
                        case 0:
                            ((hn9) n25Var.f.b).C0();
                            return;
                        default:
                            ((hn9) n25Var.f.b).C0();
                            return;
                    }
                }
            }).withEndAction(null).start();
            return;
        }
        final byte b2 = b;
        x25Var.animate().alpha(0.0f).scaleX(0.97f).scaleY(0.97f).setDuration(150L).setInterpolator(i63.g).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final n25 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b22 = b2;
                n25 n25Var = this.b;
                switch (b22) {
                    case 0:
                        ((hn9) n25Var.f.b).C0();
                        return;
                    default:
                        ((hn9) n25Var.f.b).C0();
                        return;
                }
            }
        }).withEndAction(new d25(this, (byte) 4)).start();
    }
}
