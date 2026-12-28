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
public final class m25 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public ValueAnimator F;
    public fha G;
    public h51 H;
    public l65 I;
    public final int a;
    public final ol9 b;
    public final di0 c;
    public final wie d;
    public final int e;
    public final p77 f;
    public final FrameLayout g;
    public final i25 h;
    public final w25 i;
    public final LinearLayout j;
    public final TextView k;
    public final TextView l;
    public final EditTextBoldCursor m;
    public final TextView n;
    public final ImageView o;
    public final ImageView p;
    public int q;
    public final fha r;
    public final fha s;
    public final fha t;
    public final fha u;
    public final fha v;
    public final k25 w;
    public final lq4 x;
    public String z;
    public String y = "";
    public boolean E = true;
    public final c25 J = new c25(this, (byte) 5);

    public m25(ol9 ol9Var, di0 di0Var, wie wieVar, p77 p77Var) {
        ae3 ae3Var = new ae3(this, (byte) 9);
        this.b = ol9Var;
        this.c = di0Var;
        this.d = wieVar;
        int currentAccount = ol9Var.getCurrentAccount();
        this.e = currentAccount;
        this.f = p77Var;
        Activity parentActivity = ol9Var.getParentActivity();
        nn0 m = ksg.m(wieVar);
        int ceil = (int) Math.ceil(Math.abs(m.r) + (m.n * 3.5f));
        this.a = ceil;
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        int M = nm.M(6.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setMinimumWidth(nm.M(58.0f));
        in0 c = di0Var.d.c(frameLayout, ksg.m(wieVar), false);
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
        linearLayout.addView(this.k, nqh.r(-2, -2, 5));
        linearLayout.addView(this.l, nqh.t(-2, -2, 5, 0, 1, 0, 0));
        frameLayout.addView(linearLayout, nqh.c(-1.0f, -2));
        cxh.b(frameLayout, 0.04f, 1.5f);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final m25 b;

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
                m25 m25Var = this.b;
                switch (b) {
                    case 0:
                        ol9 ol9Var2 = m25Var.b;
                        vta simpleMenuOverlay = ol9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m25Var.r.b).isAttachedToWindow()) {
                            g16 K = g16.K(ol9Var2, (LinearLayout) m25Var.r.b);
                            final ol9 ol9Var3 = (ol9) m25Var.f.b;
                            dl9 dl9Var = ol9Var3.d;
                            cl9 cl9Var = dl9Var.r;
                            cl9 cl9Var2 = cl9.b;
                            cl9[] cl9VarArr = {cl9.d, cl9Var2, cl9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                cl9 cl9Var3 = cl9VarArr[i2];
                                int i3 = i;
                                if (cl9Var != cl9Var3 && (cl9Var3 != cl9Var2 || cl9Var != cl9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new e89(ol9Var3, cl9Var3, (byte) 21), ki6.M0(cl9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((dl9Var.f() ? 1 : 0) + (dl9Var.g() ? 1 : 0) + (dl9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                a8[] a8VarArr = new a8[4];
                                final d89 d89Var = new d89(ol9Var3, K, a8VarArr, (byte) 4);
                                if (dl9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r3;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749301, null), dl9Var.u);
                                    a8VarArr[b4] = K.B();
                                }
                                if (dl9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r3;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749303, null), dl9Var.t);
                                    a8VarArr[1] = K.B();
                                }
                                if (dl9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749300, null), dl9Var.v);
                                    a8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                h51 h51Var = m25Var.H;
                                if (h51Var == null) {
                                    h51Var = new h51(m25Var, (LinearLayout) m25Var.r.b, simpleMenuOverlay);
                                    m25Var.H = h51Var;
                                }
                                K.p = new sy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(h51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        m25Var.c(m25Var.s, 1);
                        return;
                    case 2:
                        m25Var.c(m25Var.t, 2);
                        return;
                    case 3:
                        m25Var.c(m25Var.u, 3);
                        return;
                    case 4:
                        m25Var.c(m25Var.v, 4);
                        return;
                    case 5:
                        wie wieVar2 = m25Var.d;
                        FrameLayout frameLayout2 = m25Var.g;
                        ol9 ol9Var4 = m25Var.b;
                        if (!m25Var.m.hasFocus()) {
                            g16 K2 = g16.K(ol9Var4, frameLayout2);
                            K2.b(2131231662, ki6.M0(2131749606, null), new c25(m25Var, (byte) 2), false);
                            K2.b(2131232513, ki6.M0(2131749607, null), new c25(m25Var, (byte) 3), false);
                            l65 l65Var = m25Var.I;
                            if (l65Var == null) {
                                l65Var = new l65(m25Var.c, new l25(ksg.m(wieVar2)), wieVar2, nm.M(6.0f));
                                m25Var.I = l65Var;
                            }
                            if (!l65Var.e(frameLayout2, m25Var.j, ol9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m25Var.j();
                        m25Var.g();
                        nm.x1(m25Var.m);
                        ((ol9) m25Var.f.b).j0();
                        return;
                    default:
                        int length = m25Var.m.length();
                        EditTextBoldCursor editTextBoldCursor = m25Var.m;
                        if (length > 0) {
                            editTextBoldCursor.setText("");
                            return;
                        }
                        nm.x1(editTextBoldCursor);
                        m25Var.g();
                        return;
                }
            }
        });
        this.g = frameLayout;
        i25 i25Var = new i25(this, parentActivity, ceil);
        kn0 kn0Var = di0Var.c;
        in0 c2 = kn0Var.c(i25Var, ksg.m(wieVar), false);
        c2.s(nm.M(18.0f));
        c2.r(ceil);
        i25Var.setBackground(c2);
        i25Var.setOrientation(1);
        i25Var.setPadding(nm.M(7.0f) + ceil, nm.M(4.0f) + ceil, ceil, nm.M(7.0f) + ceil);
        i25Var.setClickable(true);
        FrameLayout frameLayout2 = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        this.p = imageView;
        imageView.setImageResource(2131232536);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        frameLayout2.addView(imageView, nqh.d(24, 24.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        this.m = editTextBoldCursor;
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setHint(ki6.M0(2131749604, null));
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorSize(nm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new h25(this, (byte) 0));
        editTextBoldCursor.setOnEditorActionListener(new s6(this, (byte) 13));
        editTextBoldCursor.setOnFocusChangeListener(new g25(this, editTextBoldCursor, (byte) 0));
        frameLayout2.addView(editTextBoldCursor, nqh.d(-1, -1.0f, 119, 37.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        this.n.setTypeface(nm.o());
        this.n.setGravity(17);
        this.n.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        this.n.setText(ki6.M0(2131752024, null));
        this.n.setVisibility(8);
        cxh.a(this.n);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final m25 b;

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
                m25 m25Var = this.b;
                switch (b) {
                    case 0:
                        ol9 ol9Var2 = m25Var.b;
                        vta simpleMenuOverlay = ol9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m25Var.r.b).isAttachedToWindow()) {
                            g16 K = g16.K(ol9Var2, (LinearLayout) m25Var.r.b);
                            final ol9 ol9Var3 = (ol9) m25Var.f.b;
                            dl9 dl9Var = ol9Var3.d;
                            cl9 cl9Var = dl9Var.r;
                            cl9 cl9Var2 = cl9.b;
                            cl9[] cl9VarArr = {cl9.d, cl9Var2, cl9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                cl9 cl9Var3 = cl9VarArr[i2];
                                int i3 = i;
                                if (cl9Var != cl9Var3 && (cl9Var3 != cl9Var2 || cl9Var != cl9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new e89(ol9Var3, cl9Var3, (byte) 21), ki6.M0(cl9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((dl9Var.f() ? 1 : 0) + (dl9Var.g() ? 1 : 0) + (dl9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                a8[] a8VarArr = new a8[4];
                                final d89 d89Var = new d89(ol9Var3, K, a8VarArr, (byte) 4);
                                if (dl9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749301, null), dl9Var.u);
                                    a8VarArr[b4] = K.B();
                                }
                                if (dl9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749303, null), dl9Var.t);
                                    a8VarArr[1] = K.B();
                                }
                                if (dl9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749300, null), dl9Var.v);
                                    a8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                h51 h51Var = m25Var.H;
                                if (h51Var == null) {
                                    h51Var = new h51(m25Var, (LinearLayout) m25Var.r.b, simpleMenuOverlay);
                                    m25Var.H = h51Var;
                                }
                                K.p = new sy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(h51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        m25Var.c(m25Var.s, 1);
                        return;
                    case 2:
                        m25Var.c(m25Var.t, 2);
                        return;
                    case 3:
                        m25Var.c(m25Var.u, 3);
                        return;
                    case 4:
                        m25Var.c(m25Var.v, 4);
                        return;
                    case 5:
                        wie wieVar2 = m25Var.d;
                        FrameLayout frameLayout22 = m25Var.g;
                        ol9 ol9Var4 = m25Var.b;
                        if (!m25Var.m.hasFocus()) {
                            g16 K2 = g16.K(ol9Var4, frameLayout22);
                            K2.b(2131231662, ki6.M0(2131749606, null), new c25(m25Var, (byte) 2), false);
                            K2.b(2131232513, ki6.M0(2131749607, null), new c25(m25Var, (byte) 3), false);
                            l65 l65Var = m25Var.I;
                            if (l65Var == null) {
                                l65Var = new l65(m25Var.c, new l25(ksg.m(wieVar2)), wieVar2, nm.M(6.0f));
                                m25Var.I = l65Var;
                            }
                            if (!l65Var.e(frameLayout22, m25Var.j, ol9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m25Var.j();
                        m25Var.g();
                        nm.x1(m25Var.m);
                        ((ol9) m25Var.f.b).j0();
                        return;
                    default:
                        int length = m25Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m25Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        nm.x1(editTextBoldCursor2);
                        m25Var.g();
                        return;
                }
            }
        });
        frameLayout2.addView(this.n, nqh.d(-2, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        ImageView imageView2 = new ImageView(parentActivity);
        this.o = imageView2;
        imageView2.setScaleType(scaleType);
        d7 d7Var = new d7(this);
        d7Var.f = nm.M(6.0f);
        this.o.setImageDrawable(d7Var);
        this.o.setPadding(nm.M(18.66f), 0, nm.M(6.0f), 0);
        this.o.setContentDescription(ki6.M0(2131752022, null));
        this.o.setVisibility(8);
        this.o.setOnClickListener(new View.OnClickListener(this) {
            public final m25 b;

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
                m25 m25Var = this.b;
                switch (b) {
                    case 0:
                        ol9 ol9Var2 = m25Var.b;
                        vta simpleMenuOverlay = ol9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m25Var.r.b).isAttachedToWindow()) {
                            g16 K = g16.K(ol9Var2, (LinearLayout) m25Var.r.b);
                            final ol9 ol9Var3 = (ol9) m25Var.f.b;
                            dl9 dl9Var = ol9Var3.d;
                            cl9 cl9Var = dl9Var.r;
                            cl9 cl9Var2 = cl9.b;
                            cl9[] cl9VarArr = {cl9.d, cl9Var2, cl9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                cl9 cl9Var3 = cl9VarArr[i2];
                                int i3 = i;
                                if (cl9Var != cl9Var3 && (cl9Var3 != cl9Var2 || cl9Var != cl9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new e89(ol9Var3, cl9Var3, (byte) 21), ki6.M0(cl9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((dl9Var.f() ? 1 : 0) + (dl9Var.g() ? 1 : 0) + (dl9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                a8[] a8VarArr = new a8[4];
                                final d89 d89Var = new d89(ol9Var3, K, a8VarArr, (byte) 4);
                                if (dl9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749301, null), dl9Var.u);
                                    a8VarArr[b4] = K.B();
                                }
                                if (dl9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749303, null), dl9Var.t);
                                    a8VarArr[1] = K.B();
                                }
                                if (dl9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749300, null), dl9Var.v);
                                    a8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                h51 h51Var = m25Var.H;
                                if (h51Var == null) {
                                    h51Var = new h51(m25Var, (LinearLayout) m25Var.r.b, simpleMenuOverlay);
                                    m25Var.H = h51Var;
                                }
                                K.p = new sy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(h51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        m25Var.c(m25Var.s, 1);
                        return;
                    case 2:
                        m25Var.c(m25Var.t, 2);
                        return;
                    case 3:
                        m25Var.c(m25Var.u, 3);
                        return;
                    case 4:
                        m25Var.c(m25Var.v, 4);
                        return;
                    case 5:
                        wie wieVar2 = m25Var.d;
                        FrameLayout frameLayout22 = m25Var.g;
                        ol9 ol9Var4 = m25Var.b;
                        if (!m25Var.m.hasFocus()) {
                            g16 K2 = g16.K(ol9Var4, frameLayout22);
                            K2.b(2131231662, ki6.M0(2131749606, null), new c25(m25Var, (byte) 2), false);
                            K2.b(2131232513, ki6.M0(2131749607, null), new c25(m25Var, (byte) 3), false);
                            l65 l65Var = m25Var.I;
                            if (l65Var == null) {
                                l65Var = new l65(m25Var.c, new l25(ksg.m(wieVar2)), wieVar2, nm.M(6.0f));
                                m25Var.I = l65Var;
                            }
                            if (!l65Var.e(frameLayout22, m25Var.j, ol9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m25Var.j();
                        m25Var.g();
                        nm.x1(m25Var.m);
                        ((ol9) m25Var.f.b).j0();
                        return;
                    default:
                        int length = m25Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m25Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        nm.x1(editTextBoldCursor2);
                        m25Var.g();
                        return;
                }
            }
        });
        frameLayout2.addView(this.o, nqh.e(54, 40, 21));
        frameLayout2.setOnClickListener(new j(editTextBoldCursor, (byte) 1));
        i25Var.addView(frameLayout2, nqh.o(-1, 40));
        FrameLayout frameLayout3 = new FrameLayout(parentActivity);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(parentActivity);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        LinearLayout m2 = rh4.m(parentActivity, 0);
        this.r = e(parentActivity, 2131231963, ki6.M0(2131745703, null), false);
        this.s = e(parentActivity, 0, ki6.M0(2131749894, null), true);
        this.t = e(parentActivity, 0, ki6.M0(2131749890, null), true);
        this.u = e(parentActivity, 0, ki6.M0(2131749898, null), true);
        this.v = e(parentActivity, 0, ki6.M0(2131749886, null), true);
        ((LinearLayout) this.r.b).setOnClickListener(new View.OnClickListener(this) {
            public final m25 b;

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
                m25 m25Var = this.b;
                switch (b) {
                    case 0:
                        ol9 ol9Var2 = m25Var.b;
                        vta simpleMenuOverlay = ol9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m25Var.r.b).isAttachedToWindow()) {
                            g16 K = g16.K(ol9Var2, (LinearLayout) m25Var.r.b);
                            final ol9 ol9Var3 = (ol9) m25Var.f.b;
                            dl9 dl9Var = ol9Var3.d;
                            cl9 cl9Var = dl9Var.r;
                            cl9 cl9Var2 = cl9.b;
                            cl9[] cl9VarArr = {cl9.d, cl9Var2, cl9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                cl9 cl9Var3 = cl9VarArr[i2];
                                int i3 = i;
                                if (cl9Var != cl9Var3 && (cl9Var3 != cl9Var2 || cl9Var != cl9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new e89(ol9Var3, cl9Var3, (byte) 21), ki6.M0(cl9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((dl9Var.f() ? 1 : 0) + (dl9Var.g() ? 1 : 0) + (dl9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                a8[] a8VarArr = new a8[4];
                                final d89 d89Var = new d89(ol9Var3, K, a8VarArr, (byte) 4);
                                if (dl9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749301, null), dl9Var.u);
                                    a8VarArr[b4] = K.B();
                                }
                                if (dl9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749303, null), dl9Var.t);
                                    a8VarArr[1] = K.B();
                                }
                                if (dl9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749300, null), dl9Var.v);
                                    a8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                h51 h51Var = m25Var.H;
                                if (h51Var == null) {
                                    h51Var = new h51(m25Var, (LinearLayout) m25Var.r.b, simpleMenuOverlay);
                                    m25Var.H = h51Var;
                                }
                                K.p = new sy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(h51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        m25Var.c(m25Var.s, 1);
                        return;
                    case 2:
                        m25Var.c(m25Var.t, 2);
                        return;
                    case 3:
                        m25Var.c(m25Var.u, 3);
                        return;
                    case 4:
                        m25Var.c(m25Var.v, 4);
                        return;
                    case 5:
                        wie wieVar2 = m25Var.d;
                        FrameLayout frameLayout22 = m25Var.g;
                        ol9 ol9Var4 = m25Var.b;
                        if (!m25Var.m.hasFocus()) {
                            g16 K2 = g16.K(ol9Var4, frameLayout22);
                            K2.b(2131231662, ki6.M0(2131749606, null), new c25(m25Var, (byte) 2), false);
                            K2.b(2131232513, ki6.M0(2131749607, null), new c25(m25Var, (byte) 3), false);
                            l65 l65Var = m25Var.I;
                            if (l65Var == null) {
                                l65Var = new l65(m25Var.c, new l25(ksg.m(wieVar2)), wieVar2, nm.M(6.0f));
                                m25Var.I = l65Var;
                            }
                            if (!l65Var.e(frameLayout22, m25Var.j, ol9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m25Var.j();
                        m25Var.g();
                        nm.x1(m25Var.m);
                        ((ol9) m25Var.f.b).j0();
                        return;
                    default:
                        int length = m25Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m25Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        nm.x1(editTextBoldCursor2);
                        m25Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.s.b).setOnClickListener(new View.OnClickListener(this) {
            public final m25 b;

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
                m25 m25Var = this.b;
                switch (b) {
                    case 0:
                        ol9 ol9Var2 = m25Var.b;
                        vta simpleMenuOverlay = ol9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m25Var.r.b).isAttachedToWindow()) {
                            g16 K = g16.K(ol9Var2, (LinearLayout) m25Var.r.b);
                            final ol9 ol9Var3 = (ol9) m25Var.f.b;
                            dl9 dl9Var = ol9Var3.d;
                            cl9 cl9Var = dl9Var.r;
                            cl9 cl9Var2 = cl9.b;
                            cl9[] cl9VarArr = {cl9.d, cl9Var2, cl9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                cl9 cl9Var3 = cl9VarArr[i2];
                                int i3 = i;
                                if (cl9Var != cl9Var3 && (cl9Var3 != cl9Var2 || cl9Var != cl9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new e89(ol9Var3, cl9Var3, (byte) 21), ki6.M0(cl9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((dl9Var.f() ? 1 : 0) + (dl9Var.g() ? 1 : 0) + (dl9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                a8[] a8VarArr = new a8[4];
                                final d89 d89Var = new d89(ol9Var3, K, a8VarArr, (byte) 4);
                                if (dl9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749301, null), dl9Var.u);
                                    a8VarArr[b4] = K.B();
                                }
                                if (dl9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749303, null), dl9Var.t);
                                    a8VarArr[1] = K.B();
                                }
                                if (dl9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749300, null), dl9Var.v);
                                    a8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                h51 h51Var = m25Var.H;
                                if (h51Var == null) {
                                    h51Var = new h51(m25Var, (LinearLayout) m25Var.r.b, simpleMenuOverlay);
                                    m25Var.H = h51Var;
                                }
                                K.p = new sy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(h51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        m25Var.c(m25Var.s, 1);
                        return;
                    case 2:
                        m25Var.c(m25Var.t, 2);
                        return;
                    case 3:
                        m25Var.c(m25Var.u, 3);
                        return;
                    case 4:
                        m25Var.c(m25Var.v, 4);
                        return;
                    case 5:
                        wie wieVar2 = m25Var.d;
                        FrameLayout frameLayout22 = m25Var.g;
                        ol9 ol9Var4 = m25Var.b;
                        if (!m25Var.m.hasFocus()) {
                            g16 K2 = g16.K(ol9Var4, frameLayout22);
                            K2.b(2131231662, ki6.M0(2131749606, null), new c25(m25Var, (byte) 2), false);
                            K2.b(2131232513, ki6.M0(2131749607, null), new c25(m25Var, (byte) 3), false);
                            l65 l65Var = m25Var.I;
                            if (l65Var == null) {
                                l65Var = new l65(m25Var.c, new l25(ksg.m(wieVar2)), wieVar2, nm.M(6.0f));
                                m25Var.I = l65Var;
                            }
                            if (!l65Var.e(frameLayout22, m25Var.j, ol9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m25Var.j();
                        m25Var.g();
                        nm.x1(m25Var.m);
                        ((ol9) m25Var.f.b).j0();
                        return;
                    default:
                        int length = m25Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m25Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        nm.x1(editTextBoldCursor2);
                        m25Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.t.b).setOnClickListener(new View.OnClickListener(this) {
            public final m25 b;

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
                m25 m25Var = this.b;
                switch (b) {
                    case 0:
                        ol9 ol9Var2 = m25Var.b;
                        vta simpleMenuOverlay = ol9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m25Var.r.b).isAttachedToWindow()) {
                            g16 K = g16.K(ol9Var2, (LinearLayout) m25Var.r.b);
                            final ol9 ol9Var3 = (ol9) m25Var.f.b;
                            dl9 dl9Var = ol9Var3.d;
                            cl9 cl9Var = dl9Var.r;
                            cl9 cl9Var2 = cl9.b;
                            cl9[] cl9VarArr = {cl9.d, cl9Var2, cl9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                cl9 cl9Var3 = cl9VarArr[i2];
                                int i3 = i;
                                if (cl9Var != cl9Var3 && (cl9Var3 != cl9Var2 || cl9Var != cl9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new e89(ol9Var3, cl9Var3, (byte) 21), ki6.M0(cl9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((dl9Var.f() ? 1 : 0) + (dl9Var.g() ? 1 : 0) + (dl9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                a8[] a8VarArr = new a8[4];
                                final d89 d89Var = new d89(ol9Var3, K, a8VarArr, (byte) 4);
                                if (dl9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749301, null), dl9Var.u);
                                    a8VarArr[b4] = K.B();
                                }
                                if (dl9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749303, null), dl9Var.t);
                                    a8VarArr[1] = K.B();
                                }
                                if (dl9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749300, null), dl9Var.v);
                                    a8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                h51 h51Var = m25Var.H;
                                if (h51Var == null) {
                                    h51Var = new h51(m25Var, (LinearLayout) m25Var.r.b, simpleMenuOverlay);
                                    m25Var.H = h51Var;
                                }
                                K.p = new sy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(h51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        m25Var.c(m25Var.s, 1);
                        return;
                    case 2:
                        m25Var.c(m25Var.t, 2);
                        return;
                    case 3:
                        m25Var.c(m25Var.u, 3);
                        return;
                    case 4:
                        m25Var.c(m25Var.v, 4);
                        return;
                    case 5:
                        wie wieVar2 = m25Var.d;
                        FrameLayout frameLayout22 = m25Var.g;
                        ol9 ol9Var4 = m25Var.b;
                        if (!m25Var.m.hasFocus()) {
                            g16 K2 = g16.K(ol9Var4, frameLayout22);
                            K2.b(2131231662, ki6.M0(2131749606, null), new c25(m25Var, (byte) 2), false);
                            K2.b(2131232513, ki6.M0(2131749607, null), new c25(m25Var, (byte) 3), false);
                            l65 l65Var = m25Var.I;
                            if (l65Var == null) {
                                l65Var = new l65(m25Var.c, new l25(ksg.m(wieVar2)), wieVar2, nm.M(6.0f));
                                m25Var.I = l65Var;
                            }
                            if (!l65Var.e(frameLayout22, m25Var.j, ol9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m25Var.j();
                        m25Var.g();
                        nm.x1(m25Var.m);
                        ((ol9) m25Var.f.b).j0();
                        return;
                    default:
                        int length = m25Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m25Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        nm.x1(editTextBoldCursor2);
                        m25Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.u.b).setOnClickListener(new View.OnClickListener(this) {
            public final m25 b;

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
                m25 m25Var = this.b;
                switch (b) {
                    case 0:
                        ol9 ol9Var2 = m25Var.b;
                        vta simpleMenuOverlay = ol9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m25Var.r.b).isAttachedToWindow()) {
                            g16 K = g16.K(ol9Var2, (LinearLayout) m25Var.r.b);
                            final ol9 ol9Var3 = (ol9) m25Var.f.b;
                            dl9 dl9Var = ol9Var3.d;
                            cl9 cl9Var = dl9Var.r;
                            cl9 cl9Var2 = cl9.b;
                            cl9[] cl9VarArr = {cl9.d, cl9Var2, cl9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                cl9 cl9Var3 = cl9VarArr[i2];
                                int i3 = i;
                                if (cl9Var != cl9Var3 && (cl9Var3 != cl9Var2 || cl9Var != cl9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new e89(ol9Var3, cl9Var3, (byte) 21), ki6.M0(cl9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((dl9Var.f() ? 1 : 0) + (dl9Var.g() ? 1 : 0) + (dl9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                a8[] a8VarArr = new a8[4];
                                final d89 d89Var = new d89(ol9Var3, K, a8VarArr, (byte) 4);
                                if (dl9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749301, null), dl9Var.u);
                                    a8VarArr[b4] = K.B();
                                }
                                if (dl9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749303, null), dl9Var.t);
                                    a8VarArr[1] = K.B();
                                }
                                if (dl9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749300, null), dl9Var.v);
                                    a8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                h51 h51Var = m25Var.H;
                                if (h51Var == null) {
                                    h51Var = new h51(m25Var, (LinearLayout) m25Var.r.b, simpleMenuOverlay);
                                    m25Var.H = h51Var;
                                }
                                K.p = new sy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(h51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        m25Var.c(m25Var.s, 1);
                        return;
                    case 2:
                        m25Var.c(m25Var.t, 2);
                        return;
                    case 3:
                        m25Var.c(m25Var.u, 3);
                        return;
                    case 4:
                        m25Var.c(m25Var.v, 4);
                        return;
                    case 5:
                        wie wieVar2 = m25Var.d;
                        FrameLayout frameLayout22 = m25Var.g;
                        ol9 ol9Var4 = m25Var.b;
                        if (!m25Var.m.hasFocus()) {
                            g16 K2 = g16.K(ol9Var4, frameLayout22);
                            K2.b(2131231662, ki6.M0(2131749606, null), new c25(m25Var, (byte) 2), false);
                            K2.b(2131232513, ki6.M0(2131749607, null), new c25(m25Var, (byte) 3), false);
                            l65 l65Var = m25Var.I;
                            if (l65Var == null) {
                                l65Var = new l65(m25Var.c, new l25(ksg.m(wieVar2)), wieVar2, nm.M(6.0f));
                                m25Var.I = l65Var;
                            }
                            if (!l65Var.e(frameLayout22, m25Var.j, ol9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m25Var.j();
                        m25Var.g();
                        nm.x1(m25Var.m);
                        ((ol9) m25Var.f.b).j0();
                        return;
                    default:
                        int length = m25Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m25Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        nm.x1(editTextBoldCursor2);
                        m25Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.v.b).setOnClickListener(new View.OnClickListener(this) {
            public final m25 b;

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
                m25 m25Var = this.b;
                switch (b) {
                    case 0:
                        ol9 ol9Var2 = m25Var.b;
                        vta simpleMenuOverlay = ol9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m25Var.r.b).isAttachedToWindow()) {
                            g16 K = g16.K(ol9Var2, (LinearLayout) m25Var.r.b);
                            final ol9 ol9Var3 = (ol9) m25Var.f.b;
                            dl9 dl9Var = ol9Var3.d;
                            cl9 cl9Var = dl9Var.r;
                            cl9 cl9Var2 = cl9.b;
                            cl9[] cl9VarArr = {cl9.d, cl9Var2, cl9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                cl9 cl9Var3 = cl9VarArr[i2];
                                int i3 = i;
                                if (cl9Var != cl9Var3 && (cl9Var3 != cl9Var2 || cl9Var != cl9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new e89(ol9Var3, cl9Var3, (byte) 21), ki6.M0(cl9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((dl9Var.f() ? 1 : 0) + (dl9Var.g() ? 1 : 0) + (dl9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                a8[] a8VarArr = new a8[4];
                                final d89 d89Var = new d89(ol9Var3, K, a8VarArr, (byte) 4);
                                if (dl9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749301, null), dl9Var.u);
                                    a8VarArr[b4] = K.B();
                                }
                                if (dl9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749303, null), dl9Var.t);
                                    a8VarArr[1] = K.B();
                                }
                                if (dl9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            d89 d89Var2 = d89Var;
                                            ol9 ol9Var4 = ol9Var3;
                                            switch (b5) {
                                                case 0:
                                                    dl9 dl9Var2 = ol9Var4.d;
                                                    dl9Var2.u(dl9Var2.t, !dl9Var2.u, dl9Var2.v);
                                                    d89Var2.run();
                                                    return;
                                                case 1:
                                                    dl9 dl9Var3 = ol9Var4.d;
                                                    dl9Var3.u(!dl9Var3.t, dl9Var3.u, dl9Var3.v);
                                                    d89Var2.run();
                                                    return;
                                                default:
                                                    dl9 dl9Var4 = ol9Var4.d;
                                                    dl9Var4.u(dl9Var4.t, dl9Var4.u, !dl9Var4.v);
                                                    d89Var2.run();
                                                    return;
                                            }
                                        }
                                    }, ki6.M0(2131749300, null), dl9Var.v);
                                    a8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                h51 h51Var = m25Var.H;
                                if (h51Var == null) {
                                    h51Var = new h51(m25Var, (LinearLayout) m25Var.r.b, simpleMenuOverlay);
                                    m25Var.H = h51Var;
                                }
                                K.p = new sy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(h51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        m25Var.c(m25Var.s, 1);
                        return;
                    case 2:
                        m25Var.c(m25Var.t, 2);
                        return;
                    case 3:
                        m25Var.c(m25Var.u, 3);
                        return;
                    case 4:
                        m25Var.c(m25Var.v, 4);
                        return;
                    case 5:
                        wie wieVar2 = m25Var.d;
                        FrameLayout frameLayout22 = m25Var.g;
                        ol9 ol9Var4 = m25Var.b;
                        if (!m25Var.m.hasFocus()) {
                            g16 K2 = g16.K(ol9Var4, frameLayout22);
                            K2.b(2131231662, ki6.M0(2131749606, null), new c25(m25Var, (byte) 2), false);
                            K2.b(2131232513, ki6.M0(2131749607, null), new c25(m25Var, (byte) 3), false);
                            l65 l65Var = m25Var.I;
                            if (l65Var == null) {
                                l65Var = new l65(m25Var.c, new l25(ksg.m(wieVar2)), wieVar2, nm.M(6.0f));
                                m25Var.I = l65Var;
                            }
                            if (!l65Var.e(frameLayout22, m25Var.j, ol9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m25Var.j();
                        m25Var.g();
                        nm.x1(m25Var.m);
                        ((ol9) m25Var.f.b).j0();
                        return;
                    default:
                        int length = m25Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m25Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        nm.x1(editTextBoldCursor2);
                        m25Var.g();
                        return;
                }
            }
        });
        m2.addView((LinearLayout) this.r.b, nqh.o(-2, 28));
        m2.addView((LinearLayout) this.s.b, nqh.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        k25 k25Var = new k25(parentActivity, (LinearLayout) this.t.b);
        this.w = k25Var;
        m2.addView(k25Var, nqh.o(-2, 28));
        m2.addView((LinearLayout) this.u.b, nqh.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        m2.addView((LinearLayout) this.v.b, nqh.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        horizontalScrollView.addView(m2, new FrameLayout.LayoutParams(-2, -1));
        frameLayout3.addView(horizontalScrollView, nqh.c(28.0f, -1));
        horizontalScrollView.setHorizontalFadingEdgeEnabled(true);
        horizontalScrollView.setFadingEdgeLength(nm.M(32.0f));
        i25Var.addView(frameLayout3, nqh.k(0.0f, 4.0f, 6.0f, 0.0f, -1, 28));
        this.h = i25Var;
        this.x = new lq4(currentAccount);
        w25 w25Var = new w25(parentActivity, wieVar, ae3Var, kn0Var, ceil);
        this.i = w25Var;
        w25Var.setVisibility(8);
        Objects.requireNonNull(p77Var);
        w25Var.x = new zk4(p77Var, (byte) 25);
        a();
        k();
    }

    public static TextView b(Context context, int i) {
        TextView k = g59.k(context, 1, 11.0f);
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
        return ki6.G(i, str3, new Object[0]);
    }

    public static fha e(Context context, int i, String str, boolean z) {
        float f;
        float f2;
        fha fhaVar = new fha((byte) 7, false);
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
            ImageView l = rh4.l(context, i);
            l.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(l, nqh.t(16, 16, 16, 0, 0, 6, 0));
            fhaVar.c = l;
        }
        u25 u25Var = new u25(context);
        fhaVar.d = u25Var;
        u25Var.setTextSize(1, 14.0f);
        u25Var.setTypeface(nm.o());
        u25Var.setText(str);
        linearLayout.addView(u25Var, nqh.r(-2, -2, 16));
        if (z) {
            ImageView imageView = new ImageView(context);
            j25 j25Var = new j25();
            fhaVar.e = j25Var;
            imageView.setImageDrawable(j25Var);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(imageView, nqh.t(18, 18, 16, 0, 0, 0, 0));
        }
        fhaVar.b = linearLayout;
        cxh.b(linearLayout, 0.03f, 1.2f);
        return fhaVar;
    }

    public final void a() {
        int i = aje.A6;
        wie wieVar = this.d;
        int u0 = aje.u0(i, wieVar);
        int u02 = aje.u0(aje.s6, wieVar);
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
            editTextBoldCursor.setCursorColor(aje.u0(aje.xi, wieVar));
        }
        TextView textView3 = this.n;
        if (textView3 != null) {
            textView3.setTextColor(u0);
            textView3.setBackground(new LayerDrawable(new Drawable[]{aje.Z(nm.M(12.0f), aje.q1(0.06f, u0)), aje.W(aje.q1(0.1f, u0), nm.M(12.0f), nm.M(12.0f))}));
        }
        ImageView imageView2 = this.o;
        if (imageView2 != null) {
            this.q = u02;
            imageView2.setBackground(new InsetDrawable((Drawable) aje.d0(aje.q1(0.1f, u0), 1, -1), nm.M(18.66f), 0, nm.M(6.0f), 0));
            imageView2.invalidate();
        }
        fha[] fhaVarArr = {this.r, this.s, this.t, this.u, this.v};
        int i2 = 0;
        for (int i3 = 5; i2 < i3; i3 = 5) {
            fha fhaVar = fhaVarArr[i2];
            if (fhaVar != null) {
                ((LinearLayout) fhaVar.b).setBackground(new LayerDrawable(new Drawable[]{aje.Z(nm.M(14.0f), aje.q1(0.06f, u0)), aje.W(aje.q1(0.1f, u0), nm.M(14.0f), nm.M(14.0f))}));
                ImageView imageView3 = (ImageView) fhaVar.c;
                if (imageView3 != null) {
                    imageView3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ((u25) fhaVar.d).setTextColor(u0);
                j25 j25Var = (j25) fhaVar.e;
                if (j25Var != null) {
                    Paint paint = j25Var.a;
                    if (paint.getColor() != u0) {
                        paint.setColor(u0);
                        j25Var.invalidateSelf();
                    }
                }
            }
            i2++;
        }
        w25 w25Var = this.i;
        if (w25Var != null) {
            v25 v25Var = w25Var.n;
            int i4 = aje.A6;
            wie wieVar2 = w25Var.d;
            w25Var.e = aje.u0(i4, wieVar2);
            int u03 = aje.u0(aje.s6, wieVar2);
            w25Var.f = u03;
            w25Var.h.setTextColor(u03);
            for (int i5 = 0; i5 < v25Var.getChildCount(); i5++) {
                View childAt = v25Var.getChildAt(i5);
                if (childAt instanceof ViewGroup) {
                    childAt.setBackground(w25Var.b());
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                        if (viewGroup.getChildAt(i6) instanceof TextView) {
                            ((TextView) viewGroup.getChildAt(i6)).setTextColor(w25Var.e);
                        }
                    }
                }
            }
        }
    }

    public final void c(fha fhaVar, int i) {
        if (this.b.getParentActivity() == null) {
            return;
        }
        this.G = fhaVar;
        ol9 ol9Var = (ol9) this.f.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        ol9Var.w0(3);
                    }
                } else {
                    ol9Var.w0(2);
                }
            } else {
                ol9Var.y0();
            }
        } else {
            ol9Var.x0();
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
        ol9 ol9Var = (ol9) this.f.b;
        ol9Var.O = null;
        ol9Var.Q = null;
        ol9Var.d.v(trim);
        ol9Var.H0();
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
                lq4 lq4Var = this.x;
                if (h != null) {
                    lq4Var.e(h.title);
                    lq4Var.a(h.id);
                    return;
                }
                lq4Var.getClass();
                String replace = trim.trim().replace('\n', ' ');
                if (!replace.isEmpty()) {
                    ArrayList d = lq4Var.d();
                    for (int size = d.size() - 1; size >= 0; size--) {
                        if (((String) d.get(size)).equalsIgnoreCase(replace)) {
                            d.remove(size);
                        }
                    }
                    d.add(0, replace);
                    while (d.size() > 10) {
                        rh4.v(1, d);
                    }
                    lq4Var.a.edit().putString("market_search_recent", TextUtils.join("\n", d)).apply();
                }
            }
        }
    }

    public final void j() {
        c25 c25Var = this.J;
        nm.r(c25Var);
        this.y = "";
        EditTextBoldCursor editTextBoldCursor = this.m;
        if (!editTextBoldCursor.getText().toString().equals(this.y)) {
            editTextBoldCursor.setText(this.y);
            nm.r(c25Var);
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
            str = ki6.E(v.m().amount, ',');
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
            this.n.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(h63.h).withEndAction(null).start();
            return;
        }
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(200L).setInterpolator(h63.h).withEndAction(new c25(this, (byte) 0)).start();
    }

    public final void m() {
        w25 w25Var;
        byte b;
        w25 w25Var2;
        HashMap hashMap;
        LinearLayout a;
        cg0 cg0Var;
        String lowerCase;
        TL_stars.StarGift starGift;
        EditTextBoldCursor editTextBoldCursor = this.m;
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean z = false;
        w25 w25Var3 = this.i;
        if (hasFocus) {
            boolean z2 = this.A;
            String obj = editTextBoldCursor.getText().toString();
            ArrayList arrayList = new ArrayList();
            lq4 lq4Var = this.x;
            lq4Var.getClass();
            ArrayList arrayList2 = new ArrayList(lq4Var.b().entrySet());
            Collections.sort(arrayList2, new a23((byte) 24));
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
                            w25Var2 = w25Var3;
                            if (starGift != null && starGift.id == longValue) {
                                break;
                            }
                            w25Var3 = w25Var2;
                            i4 = i5;
                        } else {
                            w25Var2 = w25Var3;
                            starGift = null;
                            break;
                        }
                    }
                    if (starGift != null) {
                        i2++;
                        if (i2 > 3) {
                            break;
                        } else if (omh.b(starGift.title, obj)) {
                            ?? obj5 = new Object();
                            obj5.a = starGift.id;
                            obj5.b = starGift.title;
                            obj5.c = starGift.getDocument();
                            arrayList.add(obj5);
                        }
                    }
                    w25Var3 = w25Var2;
                    z = false;
                } else {
                    w25Var2 = w25Var3;
                    break;
                }
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList d = lq4Var.d();
            int size4 = d.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj6 = d.get(i6);
                i6++;
                String str = (String) obj6;
                if (h(str) == null && omh.b(str, obj)) {
                    arrayList4.add(str);
                }
            }
            w25Var = w25Var2;
            ?? r1 = w25Var.n;
            ArrayList arrayList5 = new ArrayList();
            HashMap hashMap2 = new HashMap();
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj7 = arrayList.get(i7);
                i7++;
                t25 t25Var = (t25) obj7;
                if (arrayList5.size() >= 10) {
                    break;
                }
                String str2 = "c" + t25Var.a;
                arrayList5.add(str2);
                hashMap2.put(str2, t25Var);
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
                        view.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setStartDelay(0L).setDuration(140L).setInterpolator(h63.i).withEndAction(new mj4(r1, view, (byte) 22)).start();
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
                    if (obj9 instanceof t25) {
                        t25 t25Var2 = (t25) obj9;
                        a = w25Var.a();
                        a.setPadding(nm.M(5.0f), 0, nm.M(12.0f), 0);
                        cg0 cg0Var2 = new cg0(w25Var.getContext());
                        cg0Var2.getImageReceiver().L(0);
                        TLRPC.Document document = t25Var2.c;
                        if (document != null) {
                            hashMap = hashMap3;
                            cg0Var2.k(yt5.b(document), "20_20_firstframe", yt5.c(og4.y(document.thumbs, nm.M(20.0f), false, null, false), document), "20_20", at3.f(document, aje.U6, 0.3f, null), document);
                            cg0Var = cg0Var2;
                        } else {
                            hashMap = hashMap3;
                            cg0Var = cg0Var2;
                        }
                        a.addView(cg0Var, nqh.t(20, 20, 16, 0, 0, 5, 0));
                        a.addView(w25Var.c(t25Var2.b), nqh.r(-2, -2, 16));
                        a.setOnClickListener(new uh3(w25Var, t25Var2, (byte) 22));
                        a.setOnLongClickListener(new u0(w25Var, t25Var2, (byte) 3));
                        a.setContentDescription(t25Var2.b);
                    } else {
                        hashMap = hashMap3;
                        String str5 = (String) obj9;
                        a = w25Var.a();
                        a.addView(w25Var.c(str5), nqh.r(-2, -2, 16));
                        a.setOnClickListener(new uh3(w25Var, str5, (byte) 21));
                        a.setOnLongClickListener(new u0(w25Var, str5, (byte) 2));
                        a.setContentDescription(str5);
                    }
                    a.setTag(str4);
                    r1.addView(a, Math.min(i10, r1.getChildCount()));
                    if (z2) {
                        a.setAlpha(0.0f);
                        a.setScaleX(0.7f);
                        a.setScaleY(0.7f);
                        a.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(60L).setDuration(220L).setInterpolator((h63) r1.d).start();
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
            w25Var.r = z2;
            hasFocus = !arrayList5.isEmpty();
        } else {
            w25Var = w25Var3;
            b = 1;
        }
        if (hasFocus == this.A) {
            return;
        }
        this.A = hasFocus;
        w25Var.animate().cancel();
        if (hasFocus) {
            ((ol9) this.f.b).F0();
            w25Var.setVisibility(0);
            w25Var.setAlpha(0.0f);
            w25Var.setPivotY(0.0f);
            w25Var.setPivotX(w25Var.getWidth() / 2.0f);
            w25Var.setScaleX(0.96f);
            w25Var.setScaleY(0.96f);
            w25Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(h63.h).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final m25 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b2 = r2;
                    m25 m25Var = this.b;
                    switch (b2) {
                        case 0:
                            ((ol9) m25Var.f.b).F0();
                            return;
                        default:
                            ((ol9) m25Var.f.b).F0();
                            return;
                    }
                }
            }).withEndAction(null).start();
            return;
        }
        final byte b2 = b;
        w25Var.animate().alpha(0.0f).scaleX(0.97f).scaleY(0.97f).setDuration(150L).setInterpolator(h63.g).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final m25 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b22 = b2;
                m25 m25Var = this.b;
                switch (b22) {
                    case 0:
                        ((ol9) m25Var.f.b).F0();
                        return;
                    default:
                        ((ol9) m25Var.f.b).F0();
                        return;
                }
            }
        }).withEndAction(new c25(this, (byte) 4)).start();
    }
}
