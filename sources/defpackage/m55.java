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
public final class m55 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public ValueAnimator F;
    public zjd G;
    public q51 H;
    public k95 I;
    public final int a;
    public final it9 b;
    public final zh0 c;
    public final f6c d;
    public final int e;
    public final is9 f;
    public final FrameLayout g;
    public final i55 h;
    public final w55 i;
    public final LinearLayout j;
    public final TextView k;
    public final TextView l;
    public final EditTextBoldCursor m;
    public final TextView n;
    public final ImageView o;
    public final ImageView p;
    public int q;
    public final zjd r;
    public final zjd s;
    public final zjd t;
    public final zjd u;
    public final zjd v;
    public final k55 w;
    public final hn4 x;
    public String z;
    public String y = "";
    public boolean E = true;
    public final d55 J = new d55(this, (byte) 5);

    public m55(it9 it9Var, zh0 zh0Var, f6c f6cVar, is9 is9Var) {
        br4 br4Var = new br4(this, (byte) 3);
        this.b = it9Var;
        this.c = zh0Var;
        this.d = f6cVar;
        int currentAccount = it9Var.getCurrentAccount();
        this.e = currentAccount;
        this.f = is9Var;
        Activity parentActivity = it9Var.getParentActivity();
        nn0 l = pfe.l(f6cVar);
        int ceil = (int) Math.ceil(Math.abs(l.r) + (l.n * 3.5f));
        this.a = ceil;
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        int M = cm.M(6.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setMinimumWidth(cm.M(58.0f));
        hn0 c = zh0Var.d.c(frameLayout, pfe.l(f6cVar), false);
        c.s(cm.M(23.0f));
        c.r(M);
        frameLayout.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.j = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(cm.M(15.0f), 0, cm.M(15.0f), 0);
        this.k = b(parentActivity, 2131232790);
        this.l = b(parentActivity, 2131231967);
        linearLayout.addView(this.k, zdf.r(-2, -2, 5));
        linearLayout.addView(this.l, zdf.t(-2, -2, 5, 0, 1, 0, 0));
        frameLayout.addView(linearLayout, zdf.c(-1.0f, -2));
        nkf.b(frameLayout, 0.04f, 1.5f);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final m55 b;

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
                m55 m55Var = this.b;
                switch (b) {
                    case 0:
                        it9 it9Var2 = m55Var.b;
                        i3b simpleMenuOverlay = it9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m55Var.r.b).isAttachedToWindow()) {
                            y56 K = y56.K(it9Var2, (LinearLayout) m55Var.r.b);
                            final it9 it9Var3 = m55Var.f.a;
                            ys9 ys9Var = it9Var3.d;
                            xs9 xs9Var = ys9Var.r;
                            xs9[] xs9VarArr = {xs9.d, xs9.b, xs9.c, xs9.e};
                            int[] iArr = {2131749646, 2131749644, 2131749643, 2131749645};
                            int i = 0;
                            while (i < 4) {
                                xs9 xs9Var2 = xs9VarArr[i];
                                if (xs9Var == xs9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new of9(it9Var3, xs9Var2, (byte) 21), on6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((ys9Var.f() ? 1 : 0) + (ys9Var.g() ? 1 : 0) + (ys9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final es9 es9Var = new es9(it9Var3, K, c8VarArr, (byte) 1);
                                if (ys9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r3;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749344, null), ys9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (ys9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r3;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749346, null), ys9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ys9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749343, null), ys9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q51 q51Var = m55Var.H;
                                if (q51Var == null) {
                                    q51Var = new q51(m55Var, (LinearLayout) m55Var.r.b, simpleMenuOverlay);
                                    m55Var.H = q51Var;
                                }
                                K.p = new yy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(q51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        m55Var.c(m55Var.s, 1);
                        return;
                    case 2:
                        m55Var.c(m55Var.t, 2);
                        return;
                    case 3:
                        m55Var.c(m55Var.u, 3);
                        return;
                    case 4:
                        m55Var.c(m55Var.v, 4);
                        return;
                    case 5:
                        f6c f6cVar2 = m55Var.d;
                        FrameLayout frameLayout2 = m55Var.g;
                        it9 it9Var4 = m55Var.b;
                        if (!m55Var.m.hasFocus()) {
                            y56 K2 = y56.K(it9Var4, frameLayout2);
                            K2.b(2131231661, on6.M0(2131749653, null), new d55(m55Var, (byte) 2), false);
                            K2.b(2131232512, on6.M0(2131749654, null), new d55(m55Var, (byte) 3), false);
                            k95 k95Var = m55Var.I;
                            if (k95Var == null) {
                                k95Var = new k95(m55Var.c, new l55(pfe.l(f6cVar2)), f6cVar2, cm.M(6.0f));
                                m55Var.I = k95Var;
                            }
                            if (!k95Var.d(frameLayout2, m55Var.j, it9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m55Var.j();
                        m55Var.g();
                        cm.w1(m55Var.m);
                        m55Var.f.a.j0();
                        return;
                    default:
                        int length = m55Var.m.length();
                        EditTextBoldCursor editTextBoldCursor = m55Var.m;
                        if (length > 0) {
                            editTextBoldCursor.setText("");
                            return;
                        }
                        cm.w1(editTextBoldCursor);
                        m55Var.g();
                        return;
                }
            }
        });
        this.g = frameLayout;
        i55 i55Var = new i55(this, parentActivity, ceil);
        jn0 jn0Var = zh0Var.c;
        hn0 c2 = jn0Var.c(i55Var, pfe.l(f6cVar), false);
        c2.s(cm.M(18.0f));
        c2.r(ceil);
        i55Var.setBackground(c2);
        i55Var.setOrientation(1);
        i55Var.setPadding(cm.M(7.0f) + ceil, cm.M(4.0f) + ceil, ceil, cm.M(7.0f) + ceil);
        i55Var.setClickable(true);
        FrameLayout frameLayout2 = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        this.p = imageView;
        imageView.setImageResource(2131232535);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        frameLayout2.addView(imageView, zdf.d(24, 24.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        this.m = editTextBoldCursor;
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setHint(on6.M0(2131749651, null));
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorSize(cm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new d7(this, (byte) 25));
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 12));
        editTextBoldCursor.setOnFocusChangeListener(new h55(this, editTextBoldCursor, (byte) 0));
        frameLayout2.addView(editTextBoldCursor, zdf.d(-1, -1.0f, 119, 37.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        this.n.setTypeface(cm.o());
        this.n.setGravity(17);
        this.n.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        this.n.setText(on6.M0(2131752060, null));
        this.n.setVisibility(8);
        nkf.a(this.n);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final m55 b;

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
                m55 m55Var = this.b;
                switch (b) {
                    case 0:
                        it9 it9Var2 = m55Var.b;
                        i3b simpleMenuOverlay = it9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m55Var.r.b).isAttachedToWindow()) {
                            y56 K = y56.K(it9Var2, (LinearLayout) m55Var.r.b);
                            final it9 it9Var3 = m55Var.f.a;
                            ys9 ys9Var = it9Var3.d;
                            xs9 xs9Var = ys9Var.r;
                            xs9[] xs9VarArr = {xs9.d, xs9.b, xs9.c, xs9.e};
                            int[] iArr = {2131749646, 2131749644, 2131749643, 2131749645};
                            int i = 0;
                            while (i < 4) {
                                xs9 xs9Var2 = xs9VarArr[i];
                                if (xs9Var == xs9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new of9(it9Var3, xs9Var2, (byte) 21), on6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((ys9Var.f() ? 1 : 0) + (ys9Var.g() ? 1 : 0) + (ys9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final es9 es9Var = new es9(it9Var3, K, c8VarArr, (byte) 1);
                                if (ys9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749344, null), ys9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (ys9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749346, null), ys9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ys9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749343, null), ys9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q51 q51Var = m55Var.H;
                                if (q51Var == null) {
                                    q51Var = new q51(m55Var, (LinearLayout) m55Var.r.b, simpleMenuOverlay);
                                    m55Var.H = q51Var;
                                }
                                K.p = new yy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(q51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        m55Var.c(m55Var.s, 1);
                        return;
                    case 2:
                        m55Var.c(m55Var.t, 2);
                        return;
                    case 3:
                        m55Var.c(m55Var.u, 3);
                        return;
                    case 4:
                        m55Var.c(m55Var.v, 4);
                        return;
                    case 5:
                        f6c f6cVar2 = m55Var.d;
                        FrameLayout frameLayout22 = m55Var.g;
                        it9 it9Var4 = m55Var.b;
                        if (!m55Var.m.hasFocus()) {
                            y56 K2 = y56.K(it9Var4, frameLayout22);
                            K2.b(2131231661, on6.M0(2131749653, null), new d55(m55Var, (byte) 2), false);
                            K2.b(2131232512, on6.M0(2131749654, null), new d55(m55Var, (byte) 3), false);
                            k95 k95Var = m55Var.I;
                            if (k95Var == null) {
                                k95Var = new k95(m55Var.c, new l55(pfe.l(f6cVar2)), f6cVar2, cm.M(6.0f));
                                m55Var.I = k95Var;
                            }
                            if (!k95Var.d(frameLayout22, m55Var.j, it9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m55Var.j();
                        m55Var.g();
                        cm.w1(m55Var.m);
                        m55Var.f.a.j0();
                        return;
                    default:
                        int length = m55Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m55Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        cm.w1(editTextBoldCursor2);
                        m55Var.g();
                        return;
                }
            }
        });
        frameLayout2.addView(this.n, zdf.d(-2, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        ImageView imageView2 = new ImageView(parentActivity);
        this.o = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this);
        f7Var.f = cm.M(6.0f);
        this.o.setImageDrawable(f7Var);
        this.o.setPadding(cm.M(18.66f), 0, cm.M(6.0f), 0);
        this.o.setContentDescription(on6.M0(2131752058, null));
        this.o.setVisibility(8);
        this.o.setOnClickListener(new View.OnClickListener(this) {
            public final m55 b;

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
                m55 m55Var = this.b;
                switch (b) {
                    case 0:
                        it9 it9Var2 = m55Var.b;
                        i3b simpleMenuOverlay = it9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m55Var.r.b).isAttachedToWindow()) {
                            y56 K = y56.K(it9Var2, (LinearLayout) m55Var.r.b);
                            final it9 it9Var3 = m55Var.f.a;
                            ys9 ys9Var = it9Var3.d;
                            xs9 xs9Var = ys9Var.r;
                            xs9[] xs9VarArr = {xs9.d, xs9.b, xs9.c, xs9.e};
                            int[] iArr = {2131749646, 2131749644, 2131749643, 2131749645};
                            int i = 0;
                            while (i < 4) {
                                xs9 xs9Var2 = xs9VarArr[i];
                                if (xs9Var == xs9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new of9(it9Var3, xs9Var2, (byte) 21), on6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((ys9Var.f() ? 1 : 0) + (ys9Var.g() ? 1 : 0) + (ys9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final es9 es9Var = new es9(it9Var3, K, c8VarArr, (byte) 1);
                                if (ys9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749344, null), ys9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (ys9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749346, null), ys9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ys9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749343, null), ys9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q51 q51Var = m55Var.H;
                                if (q51Var == null) {
                                    q51Var = new q51(m55Var, (LinearLayout) m55Var.r.b, simpleMenuOverlay);
                                    m55Var.H = q51Var;
                                }
                                K.p = new yy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(q51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        m55Var.c(m55Var.s, 1);
                        return;
                    case 2:
                        m55Var.c(m55Var.t, 2);
                        return;
                    case 3:
                        m55Var.c(m55Var.u, 3);
                        return;
                    case 4:
                        m55Var.c(m55Var.v, 4);
                        return;
                    case 5:
                        f6c f6cVar2 = m55Var.d;
                        FrameLayout frameLayout22 = m55Var.g;
                        it9 it9Var4 = m55Var.b;
                        if (!m55Var.m.hasFocus()) {
                            y56 K2 = y56.K(it9Var4, frameLayout22);
                            K2.b(2131231661, on6.M0(2131749653, null), new d55(m55Var, (byte) 2), false);
                            K2.b(2131232512, on6.M0(2131749654, null), new d55(m55Var, (byte) 3), false);
                            k95 k95Var = m55Var.I;
                            if (k95Var == null) {
                                k95Var = new k95(m55Var.c, new l55(pfe.l(f6cVar2)), f6cVar2, cm.M(6.0f));
                                m55Var.I = k95Var;
                            }
                            if (!k95Var.d(frameLayout22, m55Var.j, it9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m55Var.j();
                        m55Var.g();
                        cm.w1(m55Var.m);
                        m55Var.f.a.j0();
                        return;
                    default:
                        int length = m55Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m55Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        cm.w1(editTextBoldCursor2);
                        m55Var.g();
                        return;
                }
            }
        });
        frameLayout2.addView(this.o, zdf.e(54, 40, 21));
        frameLayout2.setOnClickListener(new j(editTextBoldCursor, (byte) 1));
        i55Var.addView(frameLayout2, zdf.o(-1, 40));
        FrameLayout frameLayout3 = new FrameLayout(parentActivity);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(parentActivity);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        LinearLayout m = nk4.m(parentActivity, 0);
        this.r = e(parentActivity, 2131231962, on6.M0(2131745745, null), false);
        this.s = e(parentActivity, 0, on6.M0(2131749941, null), true);
        this.t = e(parentActivity, 0, on6.M0(2131749937, null), true);
        this.u = e(parentActivity, 0, on6.M0(2131749945, null), true);
        this.v = e(parentActivity, 0, on6.M0(2131749933, null), true);
        ((LinearLayout) this.r.b).setOnClickListener(new View.OnClickListener(this) {
            public final m55 b;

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
                m55 m55Var = this.b;
                switch (b) {
                    case 0:
                        it9 it9Var2 = m55Var.b;
                        i3b simpleMenuOverlay = it9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m55Var.r.b).isAttachedToWindow()) {
                            y56 K = y56.K(it9Var2, (LinearLayout) m55Var.r.b);
                            final it9 it9Var3 = m55Var.f.a;
                            ys9 ys9Var = it9Var3.d;
                            xs9 xs9Var = ys9Var.r;
                            xs9[] xs9VarArr = {xs9.d, xs9.b, xs9.c, xs9.e};
                            int[] iArr = {2131749646, 2131749644, 2131749643, 2131749645};
                            int i = 0;
                            while (i < 4) {
                                xs9 xs9Var2 = xs9VarArr[i];
                                if (xs9Var == xs9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new of9(it9Var3, xs9Var2, (byte) 21), on6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((ys9Var.f() ? 1 : 0) + (ys9Var.g() ? 1 : 0) + (ys9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final es9 es9Var = new es9(it9Var3, K, c8VarArr, (byte) 1);
                                if (ys9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749344, null), ys9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (ys9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749346, null), ys9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ys9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749343, null), ys9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q51 q51Var = m55Var.H;
                                if (q51Var == null) {
                                    q51Var = new q51(m55Var, (LinearLayout) m55Var.r.b, simpleMenuOverlay);
                                    m55Var.H = q51Var;
                                }
                                K.p = new yy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(q51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        m55Var.c(m55Var.s, 1);
                        return;
                    case 2:
                        m55Var.c(m55Var.t, 2);
                        return;
                    case 3:
                        m55Var.c(m55Var.u, 3);
                        return;
                    case 4:
                        m55Var.c(m55Var.v, 4);
                        return;
                    case 5:
                        f6c f6cVar2 = m55Var.d;
                        FrameLayout frameLayout22 = m55Var.g;
                        it9 it9Var4 = m55Var.b;
                        if (!m55Var.m.hasFocus()) {
                            y56 K2 = y56.K(it9Var4, frameLayout22);
                            K2.b(2131231661, on6.M0(2131749653, null), new d55(m55Var, (byte) 2), false);
                            K2.b(2131232512, on6.M0(2131749654, null), new d55(m55Var, (byte) 3), false);
                            k95 k95Var = m55Var.I;
                            if (k95Var == null) {
                                k95Var = new k95(m55Var.c, new l55(pfe.l(f6cVar2)), f6cVar2, cm.M(6.0f));
                                m55Var.I = k95Var;
                            }
                            if (!k95Var.d(frameLayout22, m55Var.j, it9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m55Var.j();
                        m55Var.g();
                        cm.w1(m55Var.m);
                        m55Var.f.a.j0();
                        return;
                    default:
                        int length = m55Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m55Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        cm.w1(editTextBoldCursor2);
                        m55Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.s.b).setOnClickListener(new View.OnClickListener(this) {
            public final m55 b;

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
                m55 m55Var = this.b;
                switch (b) {
                    case 0:
                        it9 it9Var2 = m55Var.b;
                        i3b simpleMenuOverlay = it9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m55Var.r.b).isAttachedToWindow()) {
                            y56 K = y56.K(it9Var2, (LinearLayout) m55Var.r.b);
                            final it9 it9Var3 = m55Var.f.a;
                            ys9 ys9Var = it9Var3.d;
                            xs9 xs9Var = ys9Var.r;
                            xs9[] xs9VarArr = {xs9.d, xs9.b, xs9.c, xs9.e};
                            int[] iArr = {2131749646, 2131749644, 2131749643, 2131749645};
                            int i = 0;
                            while (i < 4) {
                                xs9 xs9Var2 = xs9VarArr[i];
                                if (xs9Var == xs9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new of9(it9Var3, xs9Var2, (byte) 21), on6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((ys9Var.f() ? 1 : 0) + (ys9Var.g() ? 1 : 0) + (ys9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final es9 es9Var = new es9(it9Var3, K, c8VarArr, (byte) 1);
                                if (ys9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749344, null), ys9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (ys9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749346, null), ys9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ys9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749343, null), ys9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q51 q51Var = m55Var.H;
                                if (q51Var == null) {
                                    q51Var = new q51(m55Var, (LinearLayout) m55Var.r.b, simpleMenuOverlay);
                                    m55Var.H = q51Var;
                                }
                                K.p = new yy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(q51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        m55Var.c(m55Var.s, 1);
                        return;
                    case 2:
                        m55Var.c(m55Var.t, 2);
                        return;
                    case 3:
                        m55Var.c(m55Var.u, 3);
                        return;
                    case 4:
                        m55Var.c(m55Var.v, 4);
                        return;
                    case 5:
                        f6c f6cVar2 = m55Var.d;
                        FrameLayout frameLayout22 = m55Var.g;
                        it9 it9Var4 = m55Var.b;
                        if (!m55Var.m.hasFocus()) {
                            y56 K2 = y56.K(it9Var4, frameLayout22);
                            K2.b(2131231661, on6.M0(2131749653, null), new d55(m55Var, (byte) 2), false);
                            K2.b(2131232512, on6.M0(2131749654, null), new d55(m55Var, (byte) 3), false);
                            k95 k95Var = m55Var.I;
                            if (k95Var == null) {
                                k95Var = new k95(m55Var.c, new l55(pfe.l(f6cVar2)), f6cVar2, cm.M(6.0f));
                                m55Var.I = k95Var;
                            }
                            if (!k95Var.d(frameLayout22, m55Var.j, it9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m55Var.j();
                        m55Var.g();
                        cm.w1(m55Var.m);
                        m55Var.f.a.j0();
                        return;
                    default:
                        int length = m55Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m55Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        cm.w1(editTextBoldCursor2);
                        m55Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.t.b).setOnClickListener(new View.OnClickListener(this) {
            public final m55 b;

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
                m55 m55Var = this.b;
                switch (b) {
                    case 0:
                        it9 it9Var2 = m55Var.b;
                        i3b simpleMenuOverlay = it9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m55Var.r.b).isAttachedToWindow()) {
                            y56 K = y56.K(it9Var2, (LinearLayout) m55Var.r.b);
                            final it9 it9Var3 = m55Var.f.a;
                            ys9 ys9Var = it9Var3.d;
                            xs9 xs9Var = ys9Var.r;
                            xs9[] xs9VarArr = {xs9.d, xs9.b, xs9.c, xs9.e};
                            int[] iArr = {2131749646, 2131749644, 2131749643, 2131749645};
                            int i = 0;
                            while (i < 4) {
                                xs9 xs9Var2 = xs9VarArr[i];
                                if (xs9Var == xs9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new of9(it9Var3, xs9Var2, (byte) 21), on6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((ys9Var.f() ? 1 : 0) + (ys9Var.g() ? 1 : 0) + (ys9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final es9 es9Var = new es9(it9Var3, K, c8VarArr, (byte) 1);
                                if (ys9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749344, null), ys9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (ys9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749346, null), ys9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ys9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749343, null), ys9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q51 q51Var = m55Var.H;
                                if (q51Var == null) {
                                    q51Var = new q51(m55Var, (LinearLayout) m55Var.r.b, simpleMenuOverlay);
                                    m55Var.H = q51Var;
                                }
                                K.p = new yy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(q51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        m55Var.c(m55Var.s, 1);
                        return;
                    case 2:
                        m55Var.c(m55Var.t, 2);
                        return;
                    case 3:
                        m55Var.c(m55Var.u, 3);
                        return;
                    case 4:
                        m55Var.c(m55Var.v, 4);
                        return;
                    case 5:
                        f6c f6cVar2 = m55Var.d;
                        FrameLayout frameLayout22 = m55Var.g;
                        it9 it9Var4 = m55Var.b;
                        if (!m55Var.m.hasFocus()) {
                            y56 K2 = y56.K(it9Var4, frameLayout22);
                            K2.b(2131231661, on6.M0(2131749653, null), new d55(m55Var, (byte) 2), false);
                            K2.b(2131232512, on6.M0(2131749654, null), new d55(m55Var, (byte) 3), false);
                            k95 k95Var = m55Var.I;
                            if (k95Var == null) {
                                k95Var = new k95(m55Var.c, new l55(pfe.l(f6cVar2)), f6cVar2, cm.M(6.0f));
                                m55Var.I = k95Var;
                            }
                            if (!k95Var.d(frameLayout22, m55Var.j, it9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m55Var.j();
                        m55Var.g();
                        cm.w1(m55Var.m);
                        m55Var.f.a.j0();
                        return;
                    default:
                        int length = m55Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m55Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        cm.w1(editTextBoldCursor2);
                        m55Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.u.b).setOnClickListener(new View.OnClickListener(this) {
            public final m55 b;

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
                m55 m55Var = this.b;
                switch (b) {
                    case 0:
                        it9 it9Var2 = m55Var.b;
                        i3b simpleMenuOverlay = it9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m55Var.r.b).isAttachedToWindow()) {
                            y56 K = y56.K(it9Var2, (LinearLayout) m55Var.r.b);
                            final it9 it9Var3 = m55Var.f.a;
                            ys9 ys9Var = it9Var3.d;
                            xs9 xs9Var = ys9Var.r;
                            xs9[] xs9VarArr = {xs9.d, xs9.b, xs9.c, xs9.e};
                            int[] iArr = {2131749646, 2131749644, 2131749643, 2131749645};
                            int i = 0;
                            while (i < 4) {
                                xs9 xs9Var2 = xs9VarArr[i];
                                if (xs9Var == xs9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new of9(it9Var3, xs9Var2, (byte) 21), on6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((ys9Var.f() ? 1 : 0) + (ys9Var.g() ? 1 : 0) + (ys9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final es9 es9Var = new es9(it9Var3, K, c8VarArr, (byte) 1);
                                if (ys9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749344, null), ys9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (ys9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749346, null), ys9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ys9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749343, null), ys9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q51 q51Var = m55Var.H;
                                if (q51Var == null) {
                                    q51Var = new q51(m55Var, (LinearLayout) m55Var.r.b, simpleMenuOverlay);
                                    m55Var.H = q51Var;
                                }
                                K.p = new yy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(q51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        m55Var.c(m55Var.s, 1);
                        return;
                    case 2:
                        m55Var.c(m55Var.t, 2);
                        return;
                    case 3:
                        m55Var.c(m55Var.u, 3);
                        return;
                    case 4:
                        m55Var.c(m55Var.v, 4);
                        return;
                    case 5:
                        f6c f6cVar2 = m55Var.d;
                        FrameLayout frameLayout22 = m55Var.g;
                        it9 it9Var4 = m55Var.b;
                        if (!m55Var.m.hasFocus()) {
                            y56 K2 = y56.K(it9Var4, frameLayout22);
                            K2.b(2131231661, on6.M0(2131749653, null), new d55(m55Var, (byte) 2), false);
                            K2.b(2131232512, on6.M0(2131749654, null), new d55(m55Var, (byte) 3), false);
                            k95 k95Var = m55Var.I;
                            if (k95Var == null) {
                                k95Var = new k95(m55Var.c, new l55(pfe.l(f6cVar2)), f6cVar2, cm.M(6.0f));
                                m55Var.I = k95Var;
                            }
                            if (!k95Var.d(frameLayout22, m55Var.j, it9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m55Var.j();
                        m55Var.g();
                        cm.w1(m55Var.m);
                        m55Var.f.a.j0();
                        return;
                    default:
                        int length = m55Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m55Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        cm.w1(editTextBoldCursor2);
                        m55Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.v.b).setOnClickListener(new View.OnClickListener(this) {
            public final m55 b;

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
                m55 m55Var = this.b;
                switch (b) {
                    case 0:
                        it9 it9Var2 = m55Var.b;
                        i3b simpleMenuOverlay = it9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m55Var.r.b).isAttachedToWindow()) {
                            y56 K = y56.K(it9Var2, (LinearLayout) m55Var.r.b);
                            final it9 it9Var3 = m55Var.f.a;
                            ys9 ys9Var = it9Var3.d;
                            xs9 xs9Var = ys9Var.r;
                            xs9[] xs9VarArr = {xs9.d, xs9.b, xs9.c, xs9.e};
                            int[] iArr = {2131749646, 2131749644, 2131749643, 2131749645};
                            int i = 0;
                            while (i < 4) {
                                xs9 xs9Var2 = xs9VarArr[i];
                                if (xs9Var == xs9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new of9(it9Var3, xs9Var2, (byte) 21), on6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((ys9Var.f() ? 1 : 0) + (ys9Var.g() ? 1 : 0) + (ys9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final es9 es9Var = new es9(it9Var3, K, c8VarArr, (byte) 1);
                                if (ys9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749344, null), ys9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (ys9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749346, null), ys9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ys9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            es9 es9Var2 = es9Var;
                                            it9 it9Var4 = it9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ys9 ys9Var2 = it9Var4.d;
                                                    ys9Var2.u(ys9Var2.t, !ys9Var2.u, ys9Var2.v);
                                                    es9Var2.run();
                                                    return;
                                                case 1:
                                                    ys9 ys9Var3 = it9Var4.d;
                                                    ys9Var3.u(!ys9Var3.t, ys9Var3.u, ys9Var3.v);
                                                    es9Var2.run();
                                                    return;
                                                default:
                                                    ys9 ys9Var4 = it9Var4.d;
                                                    ys9Var4.u(ys9Var4.t, ys9Var4.u, !ys9Var4.v);
                                                    es9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, on6.M0(2131749343, null), ys9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q51 q51Var = m55Var.H;
                                if (q51Var == null) {
                                    q51Var = new q51(m55Var, (LinearLayout) m55Var.r.b, simpleMenuOverlay);
                                    m55Var.H = q51Var;
                                }
                                K.p = new yy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(q51Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        m55Var.c(m55Var.s, 1);
                        return;
                    case 2:
                        m55Var.c(m55Var.t, 2);
                        return;
                    case 3:
                        m55Var.c(m55Var.u, 3);
                        return;
                    case 4:
                        m55Var.c(m55Var.v, 4);
                        return;
                    case 5:
                        f6c f6cVar2 = m55Var.d;
                        FrameLayout frameLayout22 = m55Var.g;
                        it9 it9Var4 = m55Var.b;
                        if (!m55Var.m.hasFocus()) {
                            y56 K2 = y56.K(it9Var4, frameLayout22);
                            K2.b(2131231661, on6.M0(2131749653, null), new d55(m55Var, (byte) 2), false);
                            K2.b(2131232512, on6.M0(2131749654, null), new d55(m55Var, (byte) 3), false);
                            k95 k95Var = m55Var.I;
                            if (k95Var == null) {
                                k95Var = new k95(m55Var.c, new l55(pfe.l(f6cVar2)), f6cVar2, cm.M(6.0f));
                                m55Var.I = k95Var;
                            }
                            if (!k95Var.d(frameLayout22, m55Var.j, it9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m55Var.j();
                        m55Var.g();
                        cm.w1(m55Var.m);
                        m55Var.f.a.j0();
                        return;
                    default:
                        int length = m55Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m55Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        cm.w1(editTextBoldCursor2);
                        m55Var.g();
                        return;
                }
            }
        });
        m.addView((LinearLayout) this.r.b, zdf.o(-2, 28));
        m.addView((LinearLayout) this.s.b, zdf.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        k55 k55Var = new k55(parentActivity, (LinearLayout) this.t.b);
        this.w = k55Var;
        m.addView(k55Var, zdf.o(-2, 28));
        m.addView((LinearLayout) this.u.b, zdf.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        m.addView((LinearLayout) this.v.b, zdf.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        horizontalScrollView.addView(m, new FrameLayout.LayoutParams(-2, -1));
        frameLayout3.addView(horizontalScrollView, zdf.c(28.0f, -1));
        horizontalScrollView.setHorizontalFadingEdgeEnabled(true);
        horizontalScrollView.setFadingEdgeLength(cm.M(32.0f));
        i55Var.addView(frameLayout3, zdf.k(0.0f, 4.0f, 6.0f, 0.0f, -1, 28));
        this.h = i55Var;
        this.x = new hn4(currentAccount);
        w55 w55Var = new w55(parentActivity, f6cVar, br4Var, jn0Var, ceil);
        this.i = w55Var;
        w55Var.setVisibility(8);
        Objects.requireNonNull(is9Var);
        w55Var.x = new cp4(is9Var, (byte) 18);
        a();
        k();
    }

    public static TextView b(Context context, int i) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(cm.o());
        textView.setIncludeFontPadding(false);
        textView.setSingleLine();
        textView.setGravity(21);
        Drawable mutate = context.getResources().getDrawable(i).mutate();
        mutate.setBounds(0, 0, cm.M(13.0f), cm.M(13.0f));
        textView.setCompoundDrawables(mutate, null, null, null);
        textView.setCompoundDrawablePadding(cm.M(2.0f));
        return textView;
    }

    public static String d(String str, int i, String str2, String str3) {
        if (i <= 0) {
            return str;
        }
        if (i == 1 && str2 != null) {
            return str2;
        }
        return on6.G(i, str3, new Object[0]);
    }

    public static zjd e(Context context, int i, String str, boolean z) {
        float f;
        float f2;
        zjd zjdVar = new zjd((byte) 6, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        if (i != 0) {
            f = 9.0f;
        } else {
            f = 11.0f;
        }
        int M = cm.M(f);
        if (z) {
            f2 = 5.0f;
        } else {
            f2 = 10.0f;
        }
        linearLayout.setPadding(M, 0, cm.M(f2), 0);
        if (i != 0) {
            ImageView l = nk4.l(context, i);
            l.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(l, zdf.t(16, 16, 16, 0, 0, 6, 0));
            zjdVar.c = l;
        }
        u55 u55Var = new u55(context);
        zjdVar.d = u55Var;
        u55Var.setTextSize(1, 14.0f);
        u55Var.setTypeface(cm.o());
        u55Var.setText(str);
        linearLayout.addView(u55Var, zdf.r(-2, -2, 16));
        if (z) {
            ImageView imageView = new ImageView(context);
            j55 j55Var = new j55();
            zjdVar.e = j55Var;
            imageView.setImageDrawable(j55Var);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(imageView, zdf.t(18, 18, 16, 0, 0, 0, 0));
        }
        zjdVar.b = linearLayout;
        nkf.b(linearLayout, 0.03f, 1.2f);
        return zjdVar;
    }

    public final void a() {
        int i = j6c.A6;
        f6c f6cVar = this.d;
        int u0 = j6c.u0(i, f6cVar);
        int u02 = j6c.u0(j6c.s6, f6cVar);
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
            editTextBoldCursor.setCursorColor(j6c.u0(j6c.xi, f6cVar));
        }
        TextView textView3 = this.n;
        if (textView3 != null) {
            textView3.setTextColor(u0);
            textView3.setBackground(new LayerDrawable(new Drawable[]{j6c.Y(cm.M(12.0f), j6c.p1(0.06f, u0)), j6c.V(j6c.p1(0.1f, u0), cm.M(12.0f), cm.M(12.0f))}));
        }
        ImageView imageView2 = this.o;
        if (imageView2 != null) {
            this.q = u02;
            imageView2.setBackground(new InsetDrawable((Drawable) j6c.c0(j6c.p1(0.1f, u0), 1, -1), cm.M(18.66f), 0, cm.M(6.0f), 0));
            imageView2.invalidate();
        }
        zjd[] zjdVarArr = {this.r, this.s, this.t, this.u, this.v};
        int i2 = 0;
        for (int i3 = 5; i2 < i3; i3 = 5) {
            zjd zjdVar = zjdVarArr[i2];
            if (zjdVar != null) {
                ((LinearLayout) zjdVar.b).setBackground(new LayerDrawable(new Drawable[]{j6c.Y(cm.M(14.0f), j6c.p1(0.06f, u0)), j6c.V(j6c.p1(0.1f, u0), cm.M(14.0f), cm.M(14.0f))}));
                ImageView imageView3 = (ImageView) zjdVar.c;
                if (imageView3 != null) {
                    imageView3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ((u55) zjdVar.d).setTextColor(u0);
                j55 j55Var = (j55) zjdVar.e;
                if (j55Var != null) {
                    Paint paint = j55Var.a;
                    if (paint.getColor() != u0) {
                        paint.setColor(u0);
                        j55Var.invalidateSelf();
                    }
                }
            }
            i2++;
        }
        w55 w55Var = this.i;
        if (w55Var != null) {
            v55 v55Var = w55Var.n;
            int i4 = j6c.A6;
            f6c f6cVar2 = w55Var.d;
            w55Var.e = j6c.u0(i4, f6cVar2);
            int u03 = j6c.u0(j6c.s6, f6cVar2);
            w55Var.f = u03;
            w55Var.h.setTextColor(u03);
            for (int i5 = 0; i5 < v55Var.getChildCount(); i5++) {
                View childAt = v55Var.getChildAt(i5);
                if (childAt instanceof ViewGroup) {
                    childAt.setBackground(w55Var.b());
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                        if (viewGroup.getChildAt(i6) instanceof TextView) {
                            ((TextView) viewGroup.getChildAt(i6)).setTextColor(w55Var.e);
                        }
                    }
                }
            }
        }
    }

    public final void c(zjd zjdVar, int i) {
        if (this.b.getParentActivity() == null) {
            return;
        }
        this.G = zjdVar;
        it9 it9Var = this.f.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        it9Var.x0(3);
                    }
                } else {
                    it9Var.x0(2);
                }
            } else {
                it9Var.B0();
            }
        } else {
            it9Var.y0();
        }
        this.G = null;
    }

    public final void f() {
        String trim;
        cm.r(this.J);
        String str = this.y;
        if (str == null) {
            trim = "";
        } else {
            trim = str.trim();
        }
        it9 it9Var = this.f.a;
        it9Var.P = null;
        it9Var.R = null;
        it9Var.d.v(trim);
        it9Var.L0();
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
        ArrayList arrayList = afb.v(this.e, false).H;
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
                hn4 hn4Var = this.x;
                if (h != null) {
                    hn4Var.U0(h.title);
                    hn4Var.H0(h.id);
                    return;
                }
                hn4Var.getClass();
                String replace = trim.trim().replace('\n', ' ');
                if (!replace.isEmpty()) {
                    ArrayList T0 = hn4Var.T0();
                    for (int size = T0.size() - 1; size >= 0; size--) {
                        if (((String) T0.get(size)).equalsIgnoreCase(replace)) {
                            T0.remove(size);
                        }
                    }
                    T0.add(0, replace);
                    while (T0.size() > 10) {
                        nk4.v(1, T0);
                    }
                    ((SharedPreferences) hn4Var.b).edit().putString("market_search_recent", TextUtils.join("\n", T0)).apply();
                }
            }
        }
    }

    public final void j() {
        d55 d55Var = this.J;
        cm.r(d55Var);
        this.y = "";
        EditTextBoldCursor editTextBoldCursor = this.m;
        if (!editTextBoldCursor.getText().toString().equals(this.y)) {
            editTextBoldCursor.setText(this.y);
            cm.r(d55Var);
        }
    }

    public final void k() {
        String str;
        int i = this.e;
        afb v = afb.v(i, false);
        afb v2 = afb.v(i, true);
        if (!v.e) {
            str = "…";
        } else {
            str = on6.E(v.m().amount, ',');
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
            this.n.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(i83.h).withEndAction(null).start();
            return;
        }
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(200L).setInterpolator(i83.h).withEndAction(new d55(this, (byte) 0)).start();
    }

    public final void m() {
        w55 w55Var;
        byte b;
        w55 w55Var2;
        HashMap hashMap;
        LinearLayout a;
        xf0 xf0Var;
        String lowerCase;
        TL_stars.StarGift starGift;
        EditTextBoldCursor editTextBoldCursor = this.m;
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean z = false;
        w55 w55Var3 = this.i;
        if (hasFocus) {
            boolean z2 = this.A;
            String obj = editTextBoldCursor.getText().toString();
            ArrayList arrayList = new ArrayList();
            hn4 hn4Var = this.x;
            hn4Var.getClass();
            ArrayList arrayList2 = new ArrayList(hn4Var.I0().entrySet());
            Collections.sort(arrayList2, new a43((byte) 23));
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
                    ?? r15 = afb.v(this.e, z).H;
                    int size3 = r15.size();
                    int i4 = z;
                    while (true) {
                        if (i4 < size3) {
                            Object obj4 = r15.get(i4);
                            int i5 = i4 + 1;
                            starGift = (TL_stars.StarGift) obj4;
                            w55Var2 = w55Var3;
                            if (starGift != null && starGift.id == longValue) {
                                break;
                            }
                            w55Var3 = w55Var2;
                            i4 = i5;
                        } else {
                            w55Var2 = w55Var3;
                            starGift = null;
                            break;
                        }
                    }
                    if (starGift != null) {
                        i2++;
                        if (i2 > 3) {
                            break;
                        } else if (x9f.b(starGift.title, obj)) {
                            ?? obj5 = new Object();
                            obj5.a = starGift.id;
                            obj5.b = starGift.title;
                            obj5.c = starGift.getDocument();
                            arrayList.add(obj5);
                        }
                    }
                    w55Var3 = w55Var2;
                    z = false;
                } else {
                    w55Var2 = w55Var3;
                    break;
                }
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList T0 = hn4Var.T0();
            int size4 = T0.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj6 = T0.get(i6);
                i6++;
                String str = (String) obj6;
                if (h(str) == null && x9f.b(str, obj)) {
                    arrayList4.add(str);
                }
            }
            w55Var = w55Var2;
            ?? r1 = w55Var.n;
            ArrayList arrayList5 = new ArrayList();
            HashMap hashMap2 = new HashMap();
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj7 = arrayList.get(i7);
                i7++;
                t55 t55Var = (t55) obj7;
                if (arrayList5.size() >= 10) {
                    break;
                }
                String str2 = "c" + t55Var.a;
                arrayList5.add(str2);
                hashMap2.put(str2, t55Var);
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
                        view.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setStartDelay(0L).setDuration(140L).setInterpolator(i83.i).withEndAction(new hm4(r1, view, (byte) 20)).start();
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
                    if (obj9 instanceof t55) {
                        t55 t55Var2 = (t55) obj9;
                        a = w55Var.a();
                        a.setPadding(cm.M(5.0f), 0, cm.M(12.0f), 0);
                        xf0 xf0Var2 = new xf0(w55Var.getContext());
                        xf0Var2.getImageReceiver().L(0);
                        TLRPC.Document document = t55Var2.c;
                        if (document != null) {
                            hashMap = hashMap3;
                            xf0Var2.k(qy5.b(document), "20_20_firstframe", qy5.c(kj4.x(document.thumbs, cm.M(20.0f), false, null, false), document), "20_20", av3.f(document, j6c.U6, 0.3f, null), document);
                            xf0Var = xf0Var2;
                        } else {
                            hashMap = hashMap3;
                            xf0Var = xf0Var2;
                        }
                        a.addView(xf0Var, zdf.t(20, 20, 16, 0, 0, 5, 0));
                        a.addView(w55Var.c(t55Var2.b), zdf.r(-2, -2, 16));
                        a.setOnClickListener(new tj3(w55Var, t55Var2, (byte) 22));
                        a.setOnLongClickListener(new u0(w55Var, t55Var2, (byte) 3));
                        a.setContentDescription(t55Var2.b);
                    } else {
                        hashMap = hashMap3;
                        String str5 = (String) obj9;
                        a = w55Var.a();
                        a.addView(w55Var.c(str5), zdf.r(-2, -2, 16));
                        a.setOnClickListener(new tj3(w55Var, str5, (byte) 21));
                        a.setOnLongClickListener(new u0(w55Var, str5, (byte) 2));
                        a.setContentDescription(str5);
                    }
                    a.setTag(str4);
                    r1.addView(a, Math.min(i10, r1.getChildCount()));
                    if (z2) {
                        a.setAlpha(0.0f);
                        a.setScaleX(0.7f);
                        a.setScaleY(0.7f);
                        a.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(60L).setDuration(220L).setInterpolator((i83) r1.d).start();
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
            w55Var.r = z2;
            hasFocus = !arrayList5.isEmpty();
        } else {
            w55Var = w55Var3;
            b = 1;
        }
        if (hasFocus == this.A) {
            return;
        }
        this.A = hasFocus;
        w55Var.animate().cancel();
        if (hasFocus) {
            this.f.a.J0();
            w55Var.setVisibility(0);
            w55Var.setAlpha(0.0f);
            w55Var.setPivotY(0.0f);
            w55Var.setPivotX(w55Var.getWidth() / 2.0f);
            w55Var.setScaleX(0.96f);
            w55Var.setScaleY(0.96f);
            w55Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(i83.h).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final m55 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b2 = r2;
                    m55 m55Var = this.b;
                    switch (b2) {
                        case 0:
                            m55Var.f.a.J0();
                            return;
                        default:
                            m55Var.f.a.J0();
                            return;
                    }
                }
            }).withEndAction(null).start();
            return;
        }
        final byte b2 = b;
        w55Var.animate().alpha(0.0f).scaleX(0.97f).scaleY(0.97f).setDuration(150L).setInterpolator(i83.g).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final m55 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b22 = b2;
                m55 m55Var = this.b;
                switch (b22) {
                    case 0:
                        m55Var.f.a.J0();
                        return;
                    default:
                        m55Var.f.a.J0();
                        return;
                }
            }
        }).withEndAction(new d55(this, (byte) 4)).start();
    }
}
