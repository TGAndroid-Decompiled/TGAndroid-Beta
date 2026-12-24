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
public final class s15 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public ValueAnimator F;
    public xcd G;
    public w41 H;
    public g55 I;
    public final int a;
    public final ho9 b;
    public final oh0 c;
    public final k0c d;
    public final int e;
    public final fn9 f;
    public final FrameLayout g;
    public final o15 h;
    public final c25 i;
    public final LinearLayout j;
    public final TextView k;
    public final TextView l;
    public final EditTextBoldCursor m;
    public final TextView n;
    public final ImageView o;
    public final ImageView p;
    public int q;
    public final xcd r;
    public final xcd s;
    public final xcd t;
    public final xcd u;
    public final xcd v;
    public final q15 w;
    public final pr4 x;
    public String z;
    public String y = "";
    public boolean E = true;
    public final j15 J = new j15(this, (byte) 5);

    public s15(ho9 ho9Var, oh0 oh0Var, k0c k0cVar, fn9 fn9Var) {
        en4 en4Var = new en4(this, (byte) 3);
        this.b = ho9Var;
        this.c = oh0Var;
        this.d = k0cVar;
        int currentAccount = ho9Var.getCurrentAccount();
        this.e = currentAccount;
        this.f = fn9Var;
        Activity parentActivity = ho9Var.getParentActivity();
        vm0 m = v7e.m(k0cVar);
        int ceil = (int) Math.ceil(Math.abs(m.r) + (m.n * 3.5f));
        this.a = ceil;
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        int M = bm.M(6.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setMinimumWidth(bm.M(58.0f));
        qm0 c = oh0Var.d.c(frameLayout, v7e.m(k0cVar), false);
        c.s(bm.M(23.0f));
        c.r(M);
        frameLayout.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.j = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
        this.k = b(parentActivity, 2131232790);
        this.l = b(parentActivity, 2131231967);
        linearLayout.addView(this.k, n6f.r(-2, -2, 5));
        linearLayout.addView(this.l, n6f.t(-2, -2, 5, 0, 1, 0, 0));
        frameLayout.addView(linearLayout, n6f.c(-1.0f, -2));
        bdf.b(frameLayout, 0.04f, 1.5f);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final s15 b;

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
                s15 s15Var = this.b;
                switch (b) {
                    case 0:
                        ho9 ho9Var2 = s15Var.b;
                        mxa simpleMenuOverlay = ho9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) s15Var.r.a).isAttachedToWindow()) {
                            g16 K = g16.K(ho9Var2, (LinearLayout) s15Var.r.a);
                            final ho9 ho9Var3 = s15Var.f.a;
                            wn9 wn9Var = ho9Var3.d;
                            vn9 vn9Var = wn9Var.r;
                            vn9[] vn9VarArr = {vn9.d, vn9.b, vn9.c, vn9.e};
                            int[] iArr = {2131749633, 2131749631, 2131749630, 2131749632};
                            int i = 0;
                            while (i < 4) {
                                vn9 vn9Var2 = vn9VarArr[i];
                                if (vn9Var == vn9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new yc9(ho9Var3, vn9Var2, (byte) 13), wi6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((wn9Var.f() ? 1 : 0) + (wn9Var.g() ? 1 : 0) + (wn9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final za9 za9Var = new za9(ho9Var3, K, c8VarArr, (byte) 4);
                                if (wn9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r3;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749331, null), wn9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (wn9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r3;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749333, null), wn9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (wn9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749330, null), wn9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = s15Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(s15Var, (LinearLayout) s15Var.r.a, simpleMenuOverlay);
                                    s15Var.H = w41Var;
                                }
                                K.p = new gy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        s15Var.c(s15Var.s, 1);
                        return;
                    case 2:
                        s15Var.c(s15Var.t, 2);
                        return;
                    case 3:
                        s15Var.c(s15Var.u, 3);
                        return;
                    case 4:
                        s15Var.c(s15Var.v, 4);
                        return;
                    case 5:
                        k0c k0cVar2 = s15Var.d;
                        FrameLayout frameLayout2 = s15Var.g;
                        ho9 ho9Var4 = s15Var.b;
                        if (!s15Var.m.hasFocus()) {
                            g16 K2 = g16.K(ho9Var4, frameLayout2);
                            K2.b(2131231661, wi6.M0(2131749640, null), new j15(s15Var, (byte) 2), false);
                            K2.b(2131232512, wi6.M0(2131749641, null), new j15(s15Var, (byte) 3), false);
                            g55 g55Var = s15Var.I;
                            if (g55Var == null) {
                                g55Var = new g55(s15Var.c, new r15(v7e.m(k0cVar2)), k0cVar2, bm.M(6.0f));
                                s15Var.I = g55Var;
                            }
                            if (!g55Var.d(frameLayout2, s15Var.j, ho9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        s15Var.j();
                        s15Var.g();
                        bm.x1(s15Var.m);
                        s15Var.f.a.c0();
                        return;
                    default:
                        int length = s15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor = s15Var.m;
                        if (length > 0) {
                            editTextBoldCursor.setText("");
                            return;
                        }
                        bm.x1(editTextBoldCursor);
                        s15Var.g();
                        return;
                }
            }
        });
        this.g = frameLayout;
        o15 o15Var = new o15(this, parentActivity, ceil);
        sm0 sm0Var = oh0Var.c;
        qm0 c2 = sm0Var.c(o15Var, v7e.m(k0cVar), false);
        c2.s(bm.M(18.0f));
        c2.r(ceil);
        o15Var.setBackground(c2);
        o15Var.setOrientation(1);
        o15Var.setPadding(bm.M(7.0f) + ceil, bm.M(4.0f) + ceil, ceil, bm.M(7.0f) + ceil);
        o15Var.setClickable(true);
        FrameLayout frameLayout2 = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        this.p = imageView;
        imageView.setImageResource(2131232535);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        frameLayout2.addView(imageView, n6f.d(24, 24.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        this.m = editTextBoldCursor;
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setHint(wi6.M0(2131749638, null));
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new d7(this, (byte) 25));
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 12));
        editTextBoldCursor.setOnFocusChangeListener(new n15(this, editTextBoldCursor, (byte) 0));
        frameLayout2.addView(editTextBoldCursor, n6f.d(-1, -1.0f, 119, 37.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        this.n.setTypeface(bm.o());
        this.n.setGravity(17);
        this.n.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        this.n.setText(wi6.M0(2131752057, null));
        this.n.setVisibility(8);
        bdf.a(this.n);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final s15 b;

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
                s15 s15Var = this.b;
                switch (b) {
                    case 0:
                        ho9 ho9Var2 = s15Var.b;
                        mxa simpleMenuOverlay = ho9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) s15Var.r.a).isAttachedToWindow()) {
                            g16 K = g16.K(ho9Var2, (LinearLayout) s15Var.r.a);
                            final ho9 ho9Var3 = s15Var.f.a;
                            wn9 wn9Var = ho9Var3.d;
                            vn9 vn9Var = wn9Var.r;
                            vn9[] vn9VarArr = {vn9.d, vn9.b, vn9.c, vn9.e};
                            int[] iArr = {2131749633, 2131749631, 2131749630, 2131749632};
                            int i = 0;
                            while (i < 4) {
                                vn9 vn9Var2 = vn9VarArr[i];
                                if (vn9Var == vn9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new yc9(ho9Var3, vn9Var2, (byte) 13), wi6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((wn9Var.f() ? 1 : 0) + (wn9Var.g() ? 1 : 0) + (wn9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final za9 za9Var = new za9(ho9Var3, K, c8VarArr, (byte) 4);
                                if (wn9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749331, null), wn9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (wn9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749333, null), wn9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (wn9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749330, null), wn9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = s15Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(s15Var, (LinearLayout) s15Var.r.a, simpleMenuOverlay);
                                    s15Var.H = w41Var;
                                }
                                K.p = new gy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        s15Var.c(s15Var.s, 1);
                        return;
                    case 2:
                        s15Var.c(s15Var.t, 2);
                        return;
                    case 3:
                        s15Var.c(s15Var.u, 3);
                        return;
                    case 4:
                        s15Var.c(s15Var.v, 4);
                        return;
                    case 5:
                        k0c k0cVar2 = s15Var.d;
                        FrameLayout frameLayout22 = s15Var.g;
                        ho9 ho9Var4 = s15Var.b;
                        if (!s15Var.m.hasFocus()) {
                            g16 K2 = g16.K(ho9Var4, frameLayout22);
                            K2.b(2131231661, wi6.M0(2131749640, null), new j15(s15Var, (byte) 2), false);
                            K2.b(2131232512, wi6.M0(2131749641, null), new j15(s15Var, (byte) 3), false);
                            g55 g55Var = s15Var.I;
                            if (g55Var == null) {
                                g55Var = new g55(s15Var.c, new r15(v7e.m(k0cVar2)), k0cVar2, bm.M(6.0f));
                                s15Var.I = g55Var;
                            }
                            if (!g55Var.d(frameLayout22, s15Var.j, ho9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        s15Var.j();
                        s15Var.g();
                        bm.x1(s15Var.m);
                        s15Var.f.a.c0();
                        return;
                    default:
                        int length = s15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = s15Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.x1(editTextBoldCursor2);
                        s15Var.g();
                        return;
                }
            }
        });
        frameLayout2.addView(this.n, n6f.d(-2, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        ImageView imageView2 = new ImageView(parentActivity);
        this.o = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this);
        f7Var.f = bm.M(6.0f);
        this.o.setImageDrawable(f7Var);
        this.o.setPadding(bm.M(18.66f), 0, bm.M(6.0f), 0);
        this.o.setContentDescription(wi6.M0(2131752055, null));
        this.o.setVisibility(8);
        this.o.setOnClickListener(new View.OnClickListener(this) {
            public final s15 b;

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
                s15 s15Var = this.b;
                switch (b) {
                    case 0:
                        ho9 ho9Var2 = s15Var.b;
                        mxa simpleMenuOverlay = ho9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) s15Var.r.a).isAttachedToWindow()) {
                            g16 K = g16.K(ho9Var2, (LinearLayout) s15Var.r.a);
                            final ho9 ho9Var3 = s15Var.f.a;
                            wn9 wn9Var = ho9Var3.d;
                            vn9 vn9Var = wn9Var.r;
                            vn9[] vn9VarArr = {vn9.d, vn9.b, vn9.c, vn9.e};
                            int[] iArr = {2131749633, 2131749631, 2131749630, 2131749632};
                            int i = 0;
                            while (i < 4) {
                                vn9 vn9Var2 = vn9VarArr[i];
                                if (vn9Var == vn9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new yc9(ho9Var3, vn9Var2, (byte) 13), wi6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((wn9Var.f() ? 1 : 0) + (wn9Var.g() ? 1 : 0) + (wn9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final za9 za9Var = new za9(ho9Var3, K, c8VarArr, (byte) 4);
                                if (wn9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749331, null), wn9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (wn9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749333, null), wn9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (wn9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749330, null), wn9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = s15Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(s15Var, (LinearLayout) s15Var.r.a, simpleMenuOverlay);
                                    s15Var.H = w41Var;
                                }
                                K.p = new gy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        s15Var.c(s15Var.s, 1);
                        return;
                    case 2:
                        s15Var.c(s15Var.t, 2);
                        return;
                    case 3:
                        s15Var.c(s15Var.u, 3);
                        return;
                    case 4:
                        s15Var.c(s15Var.v, 4);
                        return;
                    case 5:
                        k0c k0cVar2 = s15Var.d;
                        FrameLayout frameLayout22 = s15Var.g;
                        ho9 ho9Var4 = s15Var.b;
                        if (!s15Var.m.hasFocus()) {
                            g16 K2 = g16.K(ho9Var4, frameLayout22);
                            K2.b(2131231661, wi6.M0(2131749640, null), new j15(s15Var, (byte) 2), false);
                            K2.b(2131232512, wi6.M0(2131749641, null), new j15(s15Var, (byte) 3), false);
                            g55 g55Var = s15Var.I;
                            if (g55Var == null) {
                                g55Var = new g55(s15Var.c, new r15(v7e.m(k0cVar2)), k0cVar2, bm.M(6.0f));
                                s15Var.I = g55Var;
                            }
                            if (!g55Var.d(frameLayout22, s15Var.j, ho9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        s15Var.j();
                        s15Var.g();
                        bm.x1(s15Var.m);
                        s15Var.f.a.c0();
                        return;
                    default:
                        int length = s15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = s15Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.x1(editTextBoldCursor2);
                        s15Var.g();
                        return;
                }
            }
        });
        frameLayout2.addView(this.o, n6f.e(54, 40, 21));
        frameLayout2.setOnClickListener(new k(editTextBoldCursor, (byte) 1));
        o15Var.addView(frameLayout2, n6f.o(-1, 40));
        FrameLayout frameLayout3 = new FrameLayout(parentActivity);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(parentActivity);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        LinearLayout k = xu2.k(parentActivity, 0);
        this.r = e(parentActivity, 2131231962, wi6.M0(2131745731, null), false);
        this.s = e(parentActivity, 0, wi6.M0(2131749928, null), true);
        this.t = e(parentActivity, 0, wi6.M0(2131749924, null), true);
        this.u = e(parentActivity, 0, wi6.M0(2131749932, null), true);
        this.v = e(parentActivity, 0, wi6.M0(2131749920, null), true);
        ((LinearLayout) this.r.a).setOnClickListener(new View.OnClickListener(this) {
            public final s15 b;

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
                s15 s15Var = this.b;
                switch (b) {
                    case 0:
                        ho9 ho9Var2 = s15Var.b;
                        mxa simpleMenuOverlay = ho9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) s15Var.r.a).isAttachedToWindow()) {
                            g16 K = g16.K(ho9Var2, (LinearLayout) s15Var.r.a);
                            final ho9 ho9Var3 = s15Var.f.a;
                            wn9 wn9Var = ho9Var3.d;
                            vn9 vn9Var = wn9Var.r;
                            vn9[] vn9VarArr = {vn9.d, vn9.b, vn9.c, vn9.e};
                            int[] iArr = {2131749633, 2131749631, 2131749630, 2131749632};
                            int i = 0;
                            while (i < 4) {
                                vn9 vn9Var2 = vn9VarArr[i];
                                if (vn9Var == vn9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new yc9(ho9Var3, vn9Var2, (byte) 13), wi6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((wn9Var.f() ? 1 : 0) + (wn9Var.g() ? 1 : 0) + (wn9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final za9 za9Var = new za9(ho9Var3, K, c8VarArr, (byte) 4);
                                if (wn9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749331, null), wn9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (wn9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749333, null), wn9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (wn9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749330, null), wn9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = s15Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(s15Var, (LinearLayout) s15Var.r.a, simpleMenuOverlay);
                                    s15Var.H = w41Var;
                                }
                                K.p = new gy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        s15Var.c(s15Var.s, 1);
                        return;
                    case 2:
                        s15Var.c(s15Var.t, 2);
                        return;
                    case 3:
                        s15Var.c(s15Var.u, 3);
                        return;
                    case 4:
                        s15Var.c(s15Var.v, 4);
                        return;
                    case 5:
                        k0c k0cVar2 = s15Var.d;
                        FrameLayout frameLayout22 = s15Var.g;
                        ho9 ho9Var4 = s15Var.b;
                        if (!s15Var.m.hasFocus()) {
                            g16 K2 = g16.K(ho9Var4, frameLayout22);
                            K2.b(2131231661, wi6.M0(2131749640, null), new j15(s15Var, (byte) 2), false);
                            K2.b(2131232512, wi6.M0(2131749641, null), new j15(s15Var, (byte) 3), false);
                            g55 g55Var = s15Var.I;
                            if (g55Var == null) {
                                g55Var = new g55(s15Var.c, new r15(v7e.m(k0cVar2)), k0cVar2, bm.M(6.0f));
                                s15Var.I = g55Var;
                            }
                            if (!g55Var.d(frameLayout22, s15Var.j, ho9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        s15Var.j();
                        s15Var.g();
                        bm.x1(s15Var.m);
                        s15Var.f.a.c0();
                        return;
                    default:
                        int length = s15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = s15Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.x1(editTextBoldCursor2);
                        s15Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.s.a).setOnClickListener(new View.OnClickListener(this) {
            public final s15 b;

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
                s15 s15Var = this.b;
                switch (b) {
                    case 0:
                        ho9 ho9Var2 = s15Var.b;
                        mxa simpleMenuOverlay = ho9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) s15Var.r.a).isAttachedToWindow()) {
                            g16 K = g16.K(ho9Var2, (LinearLayout) s15Var.r.a);
                            final ho9 ho9Var3 = s15Var.f.a;
                            wn9 wn9Var = ho9Var3.d;
                            vn9 vn9Var = wn9Var.r;
                            vn9[] vn9VarArr = {vn9.d, vn9.b, vn9.c, vn9.e};
                            int[] iArr = {2131749633, 2131749631, 2131749630, 2131749632};
                            int i = 0;
                            while (i < 4) {
                                vn9 vn9Var2 = vn9VarArr[i];
                                if (vn9Var == vn9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new yc9(ho9Var3, vn9Var2, (byte) 13), wi6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((wn9Var.f() ? 1 : 0) + (wn9Var.g() ? 1 : 0) + (wn9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final za9 za9Var = new za9(ho9Var3, K, c8VarArr, (byte) 4);
                                if (wn9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749331, null), wn9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (wn9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749333, null), wn9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (wn9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749330, null), wn9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = s15Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(s15Var, (LinearLayout) s15Var.r.a, simpleMenuOverlay);
                                    s15Var.H = w41Var;
                                }
                                K.p = new gy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        s15Var.c(s15Var.s, 1);
                        return;
                    case 2:
                        s15Var.c(s15Var.t, 2);
                        return;
                    case 3:
                        s15Var.c(s15Var.u, 3);
                        return;
                    case 4:
                        s15Var.c(s15Var.v, 4);
                        return;
                    case 5:
                        k0c k0cVar2 = s15Var.d;
                        FrameLayout frameLayout22 = s15Var.g;
                        ho9 ho9Var4 = s15Var.b;
                        if (!s15Var.m.hasFocus()) {
                            g16 K2 = g16.K(ho9Var4, frameLayout22);
                            K2.b(2131231661, wi6.M0(2131749640, null), new j15(s15Var, (byte) 2), false);
                            K2.b(2131232512, wi6.M0(2131749641, null), new j15(s15Var, (byte) 3), false);
                            g55 g55Var = s15Var.I;
                            if (g55Var == null) {
                                g55Var = new g55(s15Var.c, new r15(v7e.m(k0cVar2)), k0cVar2, bm.M(6.0f));
                                s15Var.I = g55Var;
                            }
                            if (!g55Var.d(frameLayout22, s15Var.j, ho9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        s15Var.j();
                        s15Var.g();
                        bm.x1(s15Var.m);
                        s15Var.f.a.c0();
                        return;
                    default:
                        int length = s15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = s15Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.x1(editTextBoldCursor2);
                        s15Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.t.a).setOnClickListener(new View.OnClickListener(this) {
            public final s15 b;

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
                s15 s15Var = this.b;
                switch (b) {
                    case 0:
                        ho9 ho9Var2 = s15Var.b;
                        mxa simpleMenuOverlay = ho9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) s15Var.r.a).isAttachedToWindow()) {
                            g16 K = g16.K(ho9Var2, (LinearLayout) s15Var.r.a);
                            final ho9 ho9Var3 = s15Var.f.a;
                            wn9 wn9Var = ho9Var3.d;
                            vn9 vn9Var = wn9Var.r;
                            vn9[] vn9VarArr = {vn9.d, vn9.b, vn9.c, vn9.e};
                            int[] iArr = {2131749633, 2131749631, 2131749630, 2131749632};
                            int i = 0;
                            while (i < 4) {
                                vn9 vn9Var2 = vn9VarArr[i];
                                if (vn9Var == vn9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new yc9(ho9Var3, vn9Var2, (byte) 13), wi6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((wn9Var.f() ? 1 : 0) + (wn9Var.g() ? 1 : 0) + (wn9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final za9 za9Var = new za9(ho9Var3, K, c8VarArr, (byte) 4);
                                if (wn9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749331, null), wn9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (wn9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749333, null), wn9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (wn9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749330, null), wn9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = s15Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(s15Var, (LinearLayout) s15Var.r.a, simpleMenuOverlay);
                                    s15Var.H = w41Var;
                                }
                                K.p = new gy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        s15Var.c(s15Var.s, 1);
                        return;
                    case 2:
                        s15Var.c(s15Var.t, 2);
                        return;
                    case 3:
                        s15Var.c(s15Var.u, 3);
                        return;
                    case 4:
                        s15Var.c(s15Var.v, 4);
                        return;
                    case 5:
                        k0c k0cVar2 = s15Var.d;
                        FrameLayout frameLayout22 = s15Var.g;
                        ho9 ho9Var4 = s15Var.b;
                        if (!s15Var.m.hasFocus()) {
                            g16 K2 = g16.K(ho9Var4, frameLayout22);
                            K2.b(2131231661, wi6.M0(2131749640, null), new j15(s15Var, (byte) 2), false);
                            K2.b(2131232512, wi6.M0(2131749641, null), new j15(s15Var, (byte) 3), false);
                            g55 g55Var = s15Var.I;
                            if (g55Var == null) {
                                g55Var = new g55(s15Var.c, new r15(v7e.m(k0cVar2)), k0cVar2, bm.M(6.0f));
                                s15Var.I = g55Var;
                            }
                            if (!g55Var.d(frameLayout22, s15Var.j, ho9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        s15Var.j();
                        s15Var.g();
                        bm.x1(s15Var.m);
                        s15Var.f.a.c0();
                        return;
                    default:
                        int length = s15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = s15Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.x1(editTextBoldCursor2);
                        s15Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.u.a).setOnClickListener(new View.OnClickListener(this) {
            public final s15 b;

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
                s15 s15Var = this.b;
                switch (b) {
                    case 0:
                        ho9 ho9Var2 = s15Var.b;
                        mxa simpleMenuOverlay = ho9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) s15Var.r.a).isAttachedToWindow()) {
                            g16 K = g16.K(ho9Var2, (LinearLayout) s15Var.r.a);
                            final ho9 ho9Var3 = s15Var.f.a;
                            wn9 wn9Var = ho9Var3.d;
                            vn9 vn9Var = wn9Var.r;
                            vn9[] vn9VarArr = {vn9.d, vn9.b, vn9.c, vn9.e};
                            int[] iArr = {2131749633, 2131749631, 2131749630, 2131749632};
                            int i = 0;
                            while (i < 4) {
                                vn9 vn9Var2 = vn9VarArr[i];
                                if (vn9Var == vn9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new yc9(ho9Var3, vn9Var2, (byte) 13), wi6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((wn9Var.f() ? 1 : 0) + (wn9Var.g() ? 1 : 0) + (wn9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final za9 za9Var = new za9(ho9Var3, K, c8VarArr, (byte) 4);
                                if (wn9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749331, null), wn9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (wn9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749333, null), wn9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (wn9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749330, null), wn9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = s15Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(s15Var, (LinearLayout) s15Var.r.a, simpleMenuOverlay);
                                    s15Var.H = w41Var;
                                }
                                K.p = new gy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        s15Var.c(s15Var.s, 1);
                        return;
                    case 2:
                        s15Var.c(s15Var.t, 2);
                        return;
                    case 3:
                        s15Var.c(s15Var.u, 3);
                        return;
                    case 4:
                        s15Var.c(s15Var.v, 4);
                        return;
                    case 5:
                        k0c k0cVar2 = s15Var.d;
                        FrameLayout frameLayout22 = s15Var.g;
                        ho9 ho9Var4 = s15Var.b;
                        if (!s15Var.m.hasFocus()) {
                            g16 K2 = g16.K(ho9Var4, frameLayout22);
                            K2.b(2131231661, wi6.M0(2131749640, null), new j15(s15Var, (byte) 2), false);
                            K2.b(2131232512, wi6.M0(2131749641, null), new j15(s15Var, (byte) 3), false);
                            g55 g55Var = s15Var.I;
                            if (g55Var == null) {
                                g55Var = new g55(s15Var.c, new r15(v7e.m(k0cVar2)), k0cVar2, bm.M(6.0f));
                                s15Var.I = g55Var;
                            }
                            if (!g55Var.d(frameLayout22, s15Var.j, ho9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        s15Var.j();
                        s15Var.g();
                        bm.x1(s15Var.m);
                        s15Var.f.a.c0();
                        return;
                    default:
                        int length = s15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = s15Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.x1(editTextBoldCursor2);
                        s15Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.v.a).setOnClickListener(new View.OnClickListener(this) {
            public final s15 b;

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
                s15 s15Var = this.b;
                switch (b) {
                    case 0:
                        ho9 ho9Var2 = s15Var.b;
                        mxa simpleMenuOverlay = ho9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) s15Var.r.a).isAttachedToWindow()) {
                            g16 K = g16.K(ho9Var2, (LinearLayout) s15Var.r.a);
                            final ho9 ho9Var3 = s15Var.f.a;
                            wn9 wn9Var = ho9Var3.d;
                            vn9 vn9Var = wn9Var.r;
                            vn9[] vn9VarArr = {vn9.d, vn9.b, vn9.c, vn9.e};
                            int[] iArr = {2131749633, 2131749631, 2131749630, 2131749632};
                            int i = 0;
                            while (i < 4) {
                                vn9 vn9Var2 = vn9VarArr[i];
                                if (vn9Var == vn9Var2) {
                                    z = true;
                                } else {
                                    z = z2;
                                }
                                byte b3 = b2;
                                K.h(new yc9(ho9Var3, vn9Var2, (byte) 13), wi6.M0(iArr[i], str), z);
                                i++;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            final byte b4 = b2;
                            if ((wn9Var.f() ? 1 : 0) + (wn9Var.g() ? 1 : 0) + (wn9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final za9 za9Var = new za9(ho9Var3, K, c8VarArr, (byte) 4);
                                if (wn9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749331, null), wn9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (wn9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749333, null), wn9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (wn9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b5) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    return;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    return;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, wi6.M0(2131749330, null), wn9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = s15Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(s15Var, (LinearLayout) s15Var.r.a, simpleMenuOverlay);
                                    s15Var.H = w41Var;
                                }
                                K.p = new gy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        s15Var.c(s15Var.s, 1);
                        return;
                    case 2:
                        s15Var.c(s15Var.t, 2);
                        return;
                    case 3:
                        s15Var.c(s15Var.u, 3);
                        return;
                    case 4:
                        s15Var.c(s15Var.v, 4);
                        return;
                    case 5:
                        k0c k0cVar2 = s15Var.d;
                        FrameLayout frameLayout22 = s15Var.g;
                        ho9 ho9Var4 = s15Var.b;
                        if (!s15Var.m.hasFocus()) {
                            g16 K2 = g16.K(ho9Var4, frameLayout22);
                            K2.b(2131231661, wi6.M0(2131749640, null), new j15(s15Var, (byte) 2), false);
                            K2.b(2131232512, wi6.M0(2131749641, null), new j15(s15Var, (byte) 3), false);
                            g55 g55Var = s15Var.I;
                            if (g55Var == null) {
                                g55Var = new g55(s15Var.c, new r15(v7e.m(k0cVar2)), k0cVar2, bm.M(6.0f));
                                s15Var.I = g55Var;
                            }
                            if (!g55Var.d(frameLayout22, s15Var.j, ho9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        s15Var.j();
                        s15Var.g();
                        bm.x1(s15Var.m);
                        s15Var.f.a.c0();
                        return;
                    default:
                        int length = s15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = s15Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        bm.x1(editTextBoldCursor2);
                        s15Var.g();
                        return;
                }
            }
        });
        k.addView((LinearLayout) this.r.a, n6f.o(-2, 28));
        k.addView((LinearLayout) this.s.a, n6f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        q15 q15Var = new q15(parentActivity, (LinearLayout) this.t.a);
        this.w = q15Var;
        k.addView(q15Var, n6f.o(-2, 28));
        k.addView((LinearLayout) this.u.a, n6f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        k.addView((LinearLayout) this.v.a, n6f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        horizontalScrollView.addView(k, new FrameLayout.LayoutParams(-2, -1));
        frameLayout3.addView(horizontalScrollView, n6f.c(28.0f, -1));
        horizontalScrollView.setHorizontalFadingEdgeEnabled(true);
        horizontalScrollView.setFadingEdgeLength(bm.M(32.0f));
        o15Var.addView(frameLayout3, n6f.k(0.0f, 4.0f, 6.0f, 0.0f, -1, 28));
        this.h = o15Var;
        this.x = new pr4(currentAccount);
        c25 c25Var = new c25(parentActivity, k0cVar, en4Var, sm0Var, ceil);
        this.i = c25Var;
        c25Var.setVisibility(8);
        Objects.requireNonNull(fn9Var);
        c25Var.x = new mn4(fn9Var, (byte) 17);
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
        return wi6.G(i, str3, new Object[0]);
    }

    public static xcd e(Context context, int i, String str, boolean z) {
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
            ImageView k = ho4.k(context, i);
            k.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(k, n6f.t(16, 16, 16, 0, 0, 6, 0));
            obj.b = k;
        }
        a25 a25Var = new a25(context);
        obj.c = a25Var;
        a25Var.setTextSize(1, 14.0f);
        a25Var.setTypeface(bm.o());
        a25Var.setText(str);
        linearLayout.addView(a25Var, n6f.r(-2, -2, 16));
        if (z) {
            ImageView imageView = new ImageView(context);
            p15 p15Var = new p15();
            obj.d = p15Var;
            imageView.setImageDrawable(p15Var);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(imageView, n6f.t(18, 18, 16, 0, 0, 0, 0));
        }
        obj.a = linearLayout;
        bdf.b(linearLayout, 0.03f, 1.2f);
        return obj;
    }

    public final void a() {
        int i = p0c.A6;
        k0c k0cVar = this.d;
        int u0 = p0c.u0(i, k0cVar);
        int u02 = p0c.u0(p0c.s6, k0cVar);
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
            editTextBoldCursor.setCursorColor(p0c.u0(p0c.xi, k0cVar));
        }
        TextView textView3 = this.n;
        if (textView3 != null) {
            textView3.setTextColor(u0);
            textView3.setBackground(new LayerDrawable(new Drawable[]{p0c.Z(bm.M(12.0f), p0c.p1(0.06f, u0)), p0c.W(p0c.p1(0.1f, u0), bm.M(12.0f), bm.M(12.0f))}));
        }
        ImageView imageView2 = this.o;
        if (imageView2 != null) {
            this.q = u02;
            imageView2.setBackground(new InsetDrawable((Drawable) p0c.d0(p0c.p1(0.1f, u0), 1, -1), bm.M(18.66f), 0, bm.M(6.0f), 0));
            imageView2.invalidate();
        }
        xcd[] xcdVarArr = {this.r, this.s, this.t, this.u, this.v};
        int i2 = 0;
        for (int i3 = 5; i2 < i3; i3 = 5) {
            xcd xcdVar = xcdVarArr[i2];
            if (xcdVar != null) {
                ((LinearLayout) xcdVar.a).setBackground(new LayerDrawable(new Drawable[]{p0c.Z(bm.M(14.0f), p0c.p1(0.06f, u0)), p0c.W(p0c.p1(0.1f, u0), bm.M(14.0f), bm.M(14.0f))}));
                ImageView imageView3 = (ImageView) xcdVar.b;
                if (imageView3 != null) {
                    imageView3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ((a25) xcdVar.c).setTextColor(u0);
                p15 p15Var = (p15) xcdVar.d;
                if (p15Var != null) {
                    Paint paint = p15Var.a;
                    if (paint.getColor() != u0) {
                        paint.setColor(u0);
                        p15Var.invalidateSelf();
                    }
                }
            }
            i2++;
        }
        c25 c25Var = this.i;
        if (c25Var != null) {
            b25 b25Var = c25Var.n;
            int i4 = p0c.A6;
            k0c k0cVar2 = c25Var.d;
            c25Var.e = p0c.u0(i4, k0cVar2);
            int u03 = p0c.u0(p0c.s6, k0cVar2);
            c25Var.f = u03;
            c25Var.h.setTextColor(u03);
            for (int i5 = 0; i5 < b25Var.getChildCount(); i5++) {
                View childAt = b25Var.getChildAt(i5);
                if (childAt instanceof ViewGroup) {
                    childAt.setBackground(c25Var.b());
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                        if (viewGroup.getChildAt(i6) instanceof TextView) {
                            ((TextView) viewGroup.getChildAt(i6)).setTextColor(c25Var.e);
                        }
                    }
                }
            }
        }
    }

    public final void c(xcd xcdVar, int i) {
        if (this.b.getParentActivity() == null) {
            return;
        }
        this.G = xcdVar;
        ho9 ho9Var = this.f.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        ho9Var.r0(3);
                    }
                } else {
                    ho9Var.r0(2);
                }
            } else {
                ho9Var.u0();
            }
        } else {
            ho9Var.s0();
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
        ho9 ho9Var = this.f.a;
        ho9Var.M = null;
        ho9Var.O = null;
        ho9Var.d.v(trim);
        ho9Var.E0();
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
        ArrayList arrayList = a9b.v(this.e, false).H;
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
                pr4 pr4Var = this.x;
                if (h != null) {
                    pr4Var.E(h.title);
                    pr4Var.r(h.id);
                    return;
                }
                pr4Var.getClass();
                String replace = trim.trim().replace('\n', ' ');
                if (!replace.isEmpty()) {
                    ArrayList y = pr4Var.y();
                    for (int size = y.size() - 1; size >= 0; size--) {
                        if (((String) y.get(size)).equalsIgnoreCase(replace)) {
                            y.remove(size);
                        }
                    }
                    y.add(0, replace);
                    while (y.size() > 10) {
                        ho4.v(1, y);
                    }
                    ((SharedPreferences) pr4Var.b).edit().putString("market_search_recent", TextUtils.join("\n", y)).apply();
                }
            }
        }
    }

    public final void j() {
        j15 j15Var = this.J;
        bm.r(j15Var);
        this.y = "";
        EditTextBoldCursor editTextBoldCursor = this.m;
        if (!editTextBoldCursor.getText().toString().equals(this.y)) {
            editTextBoldCursor.setText(this.y);
            bm.r(j15Var);
        }
    }

    public final void k() {
        String str;
        int i = this.e;
        a9b v = a9b.v(i, false);
        a9b v2 = a9b.v(i, true);
        if (!v.e) {
            str = "…";
        } else {
            str = wi6.E(v.m().amount, ',');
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
            this.n.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(a73.h).withEndAction(null).start();
            return;
        }
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(200L).setInterpolator(a73.h).withEndAction(new j15(this, (byte) 0)).start();
    }

    public final void m() {
        c25 c25Var;
        byte b;
        c25 c25Var2;
        HashMap hashMap;
        LinearLayout a;
        mf0 mf0Var;
        String lowerCase;
        TL_stars.StarGift starGift;
        EditTextBoldCursor editTextBoldCursor = this.m;
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean z = false;
        c25 c25Var3 = this.i;
        if (hasFocus) {
            boolean z2 = this.A;
            String obj = editTextBoldCursor.getText().toString();
            ArrayList arrayList = new ArrayList();
            pr4 pr4Var = this.x;
            pr4Var.getClass();
            ArrayList arrayList2 = new ArrayList(pr4Var.s().entrySet());
            Collections.sort(arrayList2, new t23((byte) 23));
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
                    ?? r15 = a9b.v(this.e, z).H;
                    int size3 = r15.size();
                    int i4 = z;
                    while (true) {
                        if (i4 < size3) {
                            Object obj4 = r15.get(i4);
                            int i5 = i4 + 1;
                            starGift = (TL_stars.StarGift) obj4;
                            c25Var2 = c25Var3;
                            if (starGift != null && starGift.id == longValue) {
                                break;
                            }
                            c25Var3 = c25Var2;
                            i4 = i5;
                        } else {
                            c25Var2 = c25Var3;
                            starGift = null;
                            break;
                        }
                    }
                    if (starGift != null) {
                        i2++;
                        if (i2 > 3) {
                            break;
                        } else if (d2f.b(starGift.title, obj)) {
                            ?? obj5 = new Object();
                            obj5.a = starGift.id;
                            obj5.b = starGift.title;
                            obj5.c = starGift.getDocument();
                            arrayList.add(obj5);
                        }
                    }
                    c25Var3 = c25Var2;
                    z = false;
                } else {
                    c25Var2 = c25Var3;
                    break;
                }
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList y = pr4Var.y();
            int size4 = y.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj6 = y.get(i6);
                i6++;
                String str = (String) obj6;
                if (h(str) == null && d2f.b(str, obj)) {
                    arrayList4.add(str);
                }
            }
            c25Var = c25Var2;
            ?? r1 = c25Var.n;
            ArrayList arrayList5 = new ArrayList();
            HashMap hashMap2 = new HashMap();
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj7 = arrayList.get(i7);
                i7++;
                z15 z15Var = (z15) obj7;
                if (arrayList5.size() >= 10) {
                    break;
                }
                String str2 = "c" + z15Var.a;
                arrayList5.add(str2);
                hashMap2.put(str2, z15Var);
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
                        view.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setStartDelay(0L).setDuration(140L).setInterpolator(a73.i).withEndAction(new pi4(r1, view, (byte) 14)).start();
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
                    if (obj9 instanceof z15) {
                        z15 z15Var2 = (z15) obj9;
                        a = c25Var.a();
                        a.setPadding(bm.M(5.0f), 0, bm.M(12.0f), 0);
                        mf0 mf0Var2 = new mf0(c25Var.getContext());
                        mf0Var2.getImageReceiver().L(0);
                        TLRPC.Document document = z15Var2.c;
                        if (document != null) {
                            hashMap = hashMap3;
                            mf0Var2.k(gu5.b(document), "20_20_firstframe", gu5.c(uf4.y(document.thumbs, bm.M(20.0f), false, null, false), document), "20_20", os3.f(document, p0c.U6, 0.3f, null), document);
                            mf0Var = mf0Var2;
                        } else {
                            hashMap = hashMap3;
                            mf0Var = mf0Var2;
                        }
                        a.addView(mf0Var, n6f.t(20, 20, 16, 0, 0, 5, 0));
                        a.addView(c25Var.c(z15Var2.b), n6f.r(-2, -2, 16));
                        a.setOnClickListener(new bh3(c25Var, z15Var2, (byte) 22));
                        a.setOnLongClickListener(new v0(c25Var, z15Var2, (byte) 3));
                        a.setContentDescription(z15Var2.b);
                    } else {
                        hashMap = hashMap3;
                        String str5 = (String) obj9;
                        a = c25Var.a();
                        a.addView(c25Var.c(str5), n6f.r(-2, -2, 16));
                        a.setOnClickListener(new bh3(c25Var, str5, (byte) 21));
                        a.setOnLongClickListener(new v0(c25Var, str5, (byte) 2));
                        a.setContentDescription(str5);
                    }
                    a.setTag(str4);
                    r1.addView(a, Math.min(i10, r1.getChildCount()));
                    if (z2) {
                        a.setAlpha(0.0f);
                        a.setScaleX(0.7f);
                        a.setScaleY(0.7f);
                        a.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(60L).setDuration(220L).setInterpolator((a73) r1.d).start();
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
            c25Var.r = z2;
            hasFocus = !arrayList5.isEmpty();
        } else {
            c25Var = c25Var3;
            b = 1;
        }
        if (hasFocus == this.A) {
            return;
        }
        this.A = hasFocus;
        c25Var.animate().cancel();
        if (hasFocus) {
            this.f.a.C0();
            c25Var.setVisibility(0);
            c25Var.setAlpha(0.0f);
            c25Var.setPivotY(0.0f);
            c25Var.setPivotX(c25Var.getWidth() / 2.0f);
            c25Var.setScaleX(0.96f);
            c25Var.setScaleY(0.96f);
            c25Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(a73.h).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final s15 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b2 = r2;
                    s15 s15Var = this.b;
                    switch (b2) {
                        case 0:
                            s15Var.f.a.C0();
                            return;
                        default:
                            s15Var.f.a.C0();
                            return;
                    }
                }
            }).withEndAction(null).start();
            return;
        }
        final byte b2 = b;
        c25Var.animate().alpha(0.0f).scaleX(0.97f).scaleY(0.97f).setDuration(150L).setInterpolator(a73.g).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final s15 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b22 = b2;
                s15 s15Var = this.b;
                switch (b22) {
                    case 0:
                        s15Var.f.a.C0();
                        return;
                    default:
                        s15Var.f.a.C0();
                        return;
                }
            }
        }).withEndAction(new j15(this, (byte) 4)).start();
    }
}
