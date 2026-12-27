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
public final class n65 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public ValueAnimator F;
    public t5f G;
    public k61 H;
    public na5 I;
    public final int a;
    public final uu9 b;
    public final wi0 c;
    public final krd d;
    public final int e;
    public final st9 f;
    public final FrameLayout g;
    public final j65 h;
    public final x65 i;
    public final LinearLayout j;
    public final TextView k;
    public final TextView l;
    public final EditTextBoldCursor m;
    public final TextView n;
    public final ImageView o;
    public final ImageView p;
    public int q;
    public final t5f r;
    public final t5f s;
    public final t5f t;
    public final t5f u;
    public final t5f v;
    public final l65 w;
    public final ju4 x;
    public String z;
    public String y = "";
    public boolean E = true;
    public final e65 J = new e65(this, (byte) 5);

    public n65(uu9 uu9Var, wi0 wi0Var, krd krdVar, st9 st9Var) {
        zo4 zo4Var = new zo4(this, (byte) 4);
        this.b = uu9Var;
        this.c = wi0Var;
        this.d = krdVar;
        int currentAccount = uu9Var.getCurrentAccount();
        this.e = currentAccount;
        this.f = st9Var;
        Activity parentActivity = uu9Var.getParentActivity();
        jo0 m = r1g.m(krdVar);
        int ceil = (int) Math.ceil(Math.abs(m.r) + (m.n * 3.5f));
        this.a = ceil;
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        int M = an.M(6.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setMinimumWidth(an.M(58.0f));
        eo0 c = wi0Var.d.c(frameLayout, r1g.m(krdVar), false);
        c.s(an.M(23.0f));
        c.r(M);
        frameLayout.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.j = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(an.M(15.0f), 0, an.M(15.0f), 0);
        this.k = b(parentActivity, 2131232791);
        this.l = b(parentActivity, 2131231968);
        linearLayout.addView(this.k, tzg.r(-2, -2, 5));
        linearLayout.addView(this.l, tzg.t(-2, -2, 5, 0, 1, 0, 0));
        frameLayout.addView(linearLayout, tzg.c(-1.0f, -2));
        m6h.b(frameLayout, 0.04f, 1.5f);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final n65 b;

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
                n65 n65Var = this.b;
                switch (b) {
                    case 0:
                        uu9 uu9Var2 = n65Var.b;
                        w4b simpleMenuOverlay = uu9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) n65Var.r.b).isAttachedToWindow()) {
                            y66 K = y66.K(uu9Var2, (LinearLayout) n65Var.r.b);
                            final uu9 uu9Var3 = n65Var.f.a;
                            ju9 ju9Var = uu9Var3.d;
                            iu9 iu9Var = ju9Var.r;
                            iu9 iu9Var2 = iu9.b;
                            iu9[] iu9VarArr = {iu9.d, iu9Var2, iu9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                iu9 iu9Var3 = iu9VarArr[i2];
                                int i3 = i;
                                if (iu9Var != iu9Var3 && (iu9Var3 != iu9Var2 || iu9Var != iu9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new wg9(uu9Var3, iu9Var3, (byte) 24), qo6.M0(iu9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((ju9Var.f() ? 1 : 0) + (ju9Var.g() ? 1 : 0) + (ju9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final zc9 zc9Var = new zc9(uu9Var3, K, c8VarArr, (byte) 5);
                                if (ju9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r3;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749301, null), ju9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (ju9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r3;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749303, null), ju9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ju9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749300, null), ju9Var.v);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                k61 k61Var = n65Var.H;
                                if (k61Var == null) {
                                    k61Var = new k61(n65Var, (LinearLayout) n65Var.r.b, simpleMenuOverlay);
                                    n65Var.H = k61Var;
                                }
                                K.p = new sz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(k61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        n65Var.c(n65Var.s, 1);
                        return;
                    case 2:
                        n65Var.c(n65Var.t, 2);
                        return;
                    case 3:
                        n65Var.c(n65Var.u, 3);
                        return;
                    case 4:
                        n65Var.c(n65Var.v, 4);
                        return;
                    case 5:
                        krd krdVar2 = n65Var.d;
                        FrameLayout frameLayout2 = n65Var.g;
                        uu9 uu9Var4 = n65Var.b;
                        if (!n65Var.m.hasFocus()) {
                            y66 K2 = y66.K(uu9Var4, frameLayout2);
                            K2.b(2131231662, qo6.M0(2131749606, null), new e65(n65Var, (byte) 2), false);
                            K2.b(2131232513, qo6.M0(2131749607, null), new e65(n65Var, (byte) 3), false);
                            na5 na5Var = n65Var.I;
                            if (na5Var == null) {
                                na5Var = new na5(n65Var.c, new m65(r1g.m(krdVar2)), krdVar2, an.M(6.0f));
                                n65Var.I = na5Var;
                            }
                            if (!na5Var.e(frameLayout2, n65Var.j, uu9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        n65Var.j();
                        n65Var.g();
                        an.x1(n65Var.m);
                        n65Var.f.a.j0();
                        return;
                    default:
                        int length = n65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor = n65Var.m;
                        if (length > 0) {
                            editTextBoldCursor.setText("");
                            return;
                        }
                        an.x1(editTextBoldCursor);
                        n65Var.g();
                        return;
                }
            }
        });
        this.g = frameLayout;
        j65 j65Var = new j65(this, parentActivity, ceil);
        go0 go0Var = wi0Var.c;
        eo0 c2 = go0Var.c(j65Var, r1g.m(krdVar), false);
        c2.s(an.M(18.0f));
        c2.r(ceil);
        j65Var.setBackground(c2);
        j65Var.setOrientation(1);
        j65Var.setPadding(an.M(7.0f) + ceil, an.M(4.0f) + ceil, ceil, an.M(7.0f) + ceil);
        j65Var.setClickable(true);
        FrameLayout frameLayout2 = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        this.p = imageView;
        imageView.setImageResource(2131232536);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        frameLayout2.addView(imageView, tzg.d(24, 24.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        this.m = editTextBoldCursor;
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setHint(qo6.M0(2131749604, null));
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new d7(this, (byte) 26));
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 13));
        editTextBoldCursor.setOnFocusChangeListener(new i65(this, editTextBoldCursor, (byte) 0));
        frameLayout2.addView(editTextBoldCursor, tzg.d(-1, -1.0f, 119, 37.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        this.n.setTypeface(an.o());
        this.n.setGravity(17);
        this.n.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        this.n.setText(qo6.M0(2131752024, null));
        this.n.setVisibility(8);
        m6h.a(this.n);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final n65 b;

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
                n65 n65Var = this.b;
                switch (b) {
                    case 0:
                        uu9 uu9Var2 = n65Var.b;
                        w4b simpleMenuOverlay = uu9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) n65Var.r.b).isAttachedToWindow()) {
                            y66 K = y66.K(uu9Var2, (LinearLayout) n65Var.r.b);
                            final uu9 uu9Var3 = n65Var.f.a;
                            ju9 ju9Var = uu9Var3.d;
                            iu9 iu9Var = ju9Var.r;
                            iu9 iu9Var2 = iu9.b;
                            iu9[] iu9VarArr = {iu9.d, iu9Var2, iu9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                iu9 iu9Var3 = iu9VarArr[i2];
                                int i3 = i;
                                if (iu9Var != iu9Var3 && (iu9Var3 != iu9Var2 || iu9Var != iu9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new wg9(uu9Var3, iu9Var3, (byte) 24), qo6.M0(iu9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((ju9Var.f() ? 1 : 0) + (ju9Var.g() ? 1 : 0) + (ju9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final zc9 zc9Var = new zc9(uu9Var3, K, c8VarArr, (byte) 5);
                                if (ju9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749301, null), ju9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (ju9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749303, null), ju9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ju9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749300, null), ju9Var.v);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                k61 k61Var = n65Var.H;
                                if (k61Var == null) {
                                    k61Var = new k61(n65Var, (LinearLayout) n65Var.r.b, simpleMenuOverlay);
                                    n65Var.H = k61Var;
                                }
                                K.p = new sz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(k61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        n65Var.c(n65Var.s, 1);
                        return;
                    case 2:
                        n65Var.c(n65Var.t, 2);
                        return;
                    case 3:
                        n65Var.c(n65Var.u, 3);
                        return;
                    case 4:
                        n65Var.c(n65Var.v, 4);
                        return;
                    case 5:
                        krd krdVar2 = n65Var.d;
                        FrameLayout frameLayout22 = n65Var.g;
                        uu9 uu9Var4 = n65Var.b;
                        if (!n65Var.m.hasFocus()) {
                            y66 K2 = y66.K(uu9Var4, frameLayout22);
                            K2.b(2131231662, qo6.M0(2131749606, null), new e65(n65Var, (byte) 2), false);
                            K2.b(2131232513, qo6.M0(2131749607, null), new e65(n65Var, (byte) 3), false);
                            na5 na5Var = n65Var.I;
                            if (na5Var == null) {
                                na5Var = new na5(n65Var.c, new m65(r1g.m(krdVar2)), krdVar2, an.M(6.0f));
                                n65Var.I = na5Var;
                            }
                            if (!na5Var.e(frameLayout22, n65Var.j, uu9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        n65Var.j();
                        n65Var.g();
                        an.x1(n65Var.m);
                        n65Var.f.a.j0();
                        return;
                    default:
                        int length = n65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = n65Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        an.x1(editTextBoldCursor2);
                        n65Var.g();
                        return;
                }
            }
        });
        frameLayout2.addView(this.n, tzg.d(-2, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        ImageView imageView2 = new ImageView(parentActivity);
        this.o = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this);
        f7Var.f = an.M(6.0f);
        this.o.setImageDrawable(f7Var);
        this.o.setPadding(an.M(18.66f), 0, an.M(6.0f), 0);
        this.o.setContentDescription(qo6.M0(2131752022, null));
        this.o.setVisibility(8);
        this.o.setOnClickListener(new View.OnClickListener(this) {
            public final n65 b;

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
                n65 n65Var = this.b;
                switch (b) {
                    case 0:
                        uu9 uu9Var2 = n65Var.b;
                        w4b simpleMenuOverlay = uu9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) n65Var.r.b).isAttachedToWindow()) {
                            y66 K = y66.K(uu9Var2, (LinearLayout) n65Var.r.b);
                            final uu9 uu9Var3 = n65Var.f.a;
                            ju9 ju9Var = uu9Var3.d;
                            iu9 iu9Var = ju9Var.r;
                            iu9 iu9Var2 = iu9.b;
                            iu9[] iu9VarArr = {iu9.d, iu9Var2, iu9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                iu9 iu9Var3 = iu9VarArr[i2];
                                int i3 = i;
                                if (iu9Var != iu9Var3 && (iu9Var3 != iu9Var2 || iu9Var != iu9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new wg9(uu9Var3, iu9Var3, (byte) 24), qo6.M0(iu9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((ju9Var.f() ? 1 : 0) + (ju9Var.g() ? 1 : 0) + (ju9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final zc9 zc9Var = new zc9(uu9Var3, K, c8VarArr, (byte) 5);
                                if (ju9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749301, null), ju9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (ju9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749303, null), ju9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ju9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749300, null), ju9Var.v);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                k61 k61Var = n65Var.H;
                                if (k61Var == null) {
                                    k61Var = new k61(n65Var, (LinearLayout) n65Var.r.b, simpleMenuOverlay);
                                    n65Var.H = k61Var;
                                }
                                K.p = new sz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(k61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        n65Var.c(n65Var.s, 1);
                        return;
                    case 2:
                        n65Var.c(n65Var.t, 2);
                        return;
                    case 3:
                        n65Var.c(n65Var.u, 3);
                        return;
                    case 4:
                        n65Var.c(n65Var.v, 4);
                        return;
                    case 5:
                        krd krdVar2 = n65Var.d;
                        FrameLayout frameLayout22 = n65Var.g;
                        uu9 uu9Var4 = n65Var.b;
                        if (!n65Var.m.hasFocus()) {
                            y66 K2 = y66.K(uu9Var4, frameLayout22);
                            K2.b(2131231662, qo6.M0(2131749606, null), new e65(n65Var, (byte) 2), false);
                            K2.b(2131232513, qo6.M0(2131749607, null), new e65(n65Var, (byte) 3), false);
                            na5 na5Var = n65Var.I;
                            if (na5Var == null) {
                                na5Var = new na5(n65Var.c, new m65(r1g.m(krdVar2)), krdVar2, an.M(6.0f));
                                n65Var.I = na5Var;
                            }
                            if (!na5Var.e(frameLayout22, n65Var.j, uu9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        n65Var.j();
                        n65Var.g();
                        an.x1(n65Var.m);
                        n65Var.f.a.j0();
                        return;
                    default:
                        int length = n65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = n65Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        an.x1(editTextBoldCursor2);
                        n65Var.g();
                        return;
                }
            }
        });
        frameLayout2.addView(this.o, tzg.e(54, 40, 21));
        frameLayout2.setOnClickListener(new j(editTextBoldCursor, (byte) 1));
        j65Var.addView(frameLayout2, tzg.o(-1, 40));
        FrameLayout frameLayout3 = new FrameLayout(parentActivity);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(parentActivity);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        LinearLayout m2 = kl4.m(parentActivity, 0);
        this.r = e(parentActivity, 2131231963, qo6.M0(2131745703, null), false);
        this.s = e(parentActivity, 0, qo6.M0(2131749894, null), true);
        this.t = e(parentActivity, 0, qo6.M0(2131749890, null), true);
        this.u = e(parentActivity, 0, qo6.M0(2131749898, null), true);
        this.v = e(parentActivity, 0, qo6.M0(2131749886, null), true);
        ((LinearLayout) this.r.b).setOnClickListener(new View.OnClickListener(this) {
            public final n65 b;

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
                n65 n65Var = this.b;
                switch (b) {
                    case 0:
                        uu9 uu9Var2 = n65Var.b;
                        w4b simpleMenuOverlay = uu9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) n65Var.r.b).isAttachedToWindow()) {
                            y66 K = y66.K(uu9Var2, (LinearLayout) n65Var.r.b);
                            final uu9 uu9Var3 = n65Var.f.a;
                            ju9 ju9Var = uu9Var3.d;
                            iu9 iu9Var = ju9Var.r;
                            iu9 iu9Var2 = iu9.b;
                            iu9[] iu9VarArr = {iu9.d, iu9Var2, iu9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                iu9 iu9Var3 = iu9VarArr[i2];
                                int i3 = i;
                                if (iu9Var != iu9Var3 && (iu9Var3 != iu9Var2 || iu9Var != iu9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new wg9(uu9Var3, iu9Var3, (byte) 24), qo6.M0(iu9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((ju9Var.f() ? 1 : 0) + (ju9Var.g() ? 1 : 0) + (ju9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final zc9 zc9Var = new zc9(uu9Var3, K, c8VarArr, (byte) 5);
                                if (ju9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749301, null), ju9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (ju9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749303, null), ju9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ju9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749300, null), ju9Var.v);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                k61 k61Var = n65Var.H;
                                if (k61Var == null) {
                                    k61Var = new k61(n65Var, (LinearLayout) n65Var.r.b, simpleMenuOverlay);
                                    n65Var.H = k61Var;
                                }
                                K.p = new sz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(k61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        n65Var.c(n65Var.s, 1);
                        return;
                    case 2:
                        n65Var.c(n65Var.t, 2);
                        return;
                    case 3:
                        n65Var.c(n65Var.u, 3);
                        return;
                    case 4:
                        n65Var.c(n65Var.v, 4);
                        return;
                    case 5:
                        krd krdVar2 = n65Var.d;
                        FrameLayout frameLayout22 = n65Var.g;
                        uu9 uu9Var4 = n65Var.b;
                        if (!n65Var.m.hasFocus()) {
                            y66 K2 = y66.K(uu9Var4, frameLayout22);
                            K2.b(2131231662, qo6.M0(2131749606, null), new e65(n65Var, (byte) 2), false);
                            K2.b(2131232513, qo6.M0(2131749607, null), new e65(n65Var, (byte) 3), false);
                            na5 na5Var = n65Var.I;
                            if (na5Var == null) {
                                na5Var = new na5(n65Var.c, new m65(r1g.m(krdVar2)), krdVar2, an.M(6.0f));
                                n65Var.I = na5Var;
                            }
                            if (!na5Var.e(frameLayout22, n65Var.j, uu9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        n65Var.j();
                        n65Var.g();
                        an.x1(n65Var.m);
                        n65Var.f.a.j0();
                        return;
                    default:
                        int length = n65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = n65Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        an.x1(editTextBoldCursor2);
                        n65Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.s.b).setOnClickListener(new View.OnClickListener(this) {
            public final n65 b;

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
                n65 n65Var = this.b;
                switch (b) {
                    case 0:
                        uu9 uu9Var2 = n65Var.b;
                        w4b simpleMenuOverlay = uu9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) n65Var.r.b).isAttachedToWindow()) {
                            y66 K = y66.K(uu9Var2, (LinearLayout) n65Var.r.b);
                            final uu9 uu9Var3 = n65Var.f.a;
                            ju9 ju9Var = uu9Var3.d;
                            iu9 iu9Var = ju9Var.r;
                            iu9 iu9Var2 = iu9.b;
                            iu9[] iu9VarArr = {iu9.d, iu9Var2, iu9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                iu9 iu9Var3 = iu9VarArr[i2];
                                int i3 = i;
                                if (iu9Var != iu9Var3 && (iu9Var3 != iu9Var2 || iu9Var != iu9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new wg9(uu9Var3, iu9Var3, (byte) 24), qo6.M0(iu9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((ju9Var.f() ? 1 : 0) + (ju9Var.g() ? 1 : 0) + (ju9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final zc9 zc9Var = new zc9(uu9Var3, K, c8VarArr, (byte) 5);
                                if (ju9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749301, null), ju9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (ju9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749303, null), ju9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ju9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749300, null), ju9Var.v);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                k61 k61Var = n65Var.H;
                                if (k61Var == null) {
                                    k61Var = new k61(n65Var, (LinearLayout) n65Var.r.b, simpleMenuOverlay);
                                    n65Var.H = k61Var;
                                }
                                K.p = new sz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(k61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        n65Var.c(n65Var.s, 1);
                        return;
                    case 2:
                        n65Var.c(n65Var.t, 2);
                        return;
                    case 3:
                        n65Var.c(n65Var.u, 3);
                        return;
                    case 4:
                        n65Var.c(n65Var.v, 4);
                        return;
                    case 5:
                        krd krdVar2 = n65Var.d;
                        FrameLayout frameLayout22 = n65Var.g;
                        uu9 uu9Var4 = n65Var.b;
                        if (!n65Var.m.hasFocus()) {
                            y66 K2 = y66.K(uu9Var4, frameLayout22);
                            K2.b(2131231662, qo6.M0(2131749606, null), new e65(n65Var, (byte) 2), false);
                            K2.b(2131232513, qo6.M0(2131749607, null), new e65(n65Var, (byte) 3), false);
                            na5 na5Var = n65Var.I;
                            if (na5Var == null) {
                                na5Var = new na5(n65Var.c, new m65(r1g.m(krdVar2)), krdVar2, an.M(6.0f));
                                n65Var.I = na5Var;
                            }
                            if (!na5Var.e(frameLayout22, n65Var.j, uu9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        n65Var.j();
                        n65Var.g();
                        an.x1(n65Var.m);
                        n65Var.f.a.j0();
                        return;
                    default:
                        int length = n65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = n65Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        an.x1(editTextBoldCursor2);
                        n65Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.t.b).setOnClickListener(new View.OnClickListener(this) {
            public final n65 b;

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
                n65 n65Var = this.b;
                switch (b) {
                    case 0:
                        uu9 uu9Var2 = n65Var.b;
                        w4b simpleMenuOverlay = uu9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) n65Var.r.b).isAttachedToWindow()) {
                            y66 K = y66.K(uu9Var2, (LinearLayout) n65Var.r.b);
                            final uu9 uu9Var3 = n65Var.f.a;
                            ju9 ju9Var = uu9Var3.d;
                            iu9 iu9Var = ju9Var.r;
                            iu9 iu9Var2 = iu9.b;
                            iu9[] iu9VarArr = {iu9.d, iu9Var2, iu9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                iu9 iu9Var3 = iu9VarArr[i2];
                                int i3 = i;
                                if (iu9Var != iu9Var3 && (iu9Var3 != iu9Var2 || iu9Var != iu9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new wg9(uu9Var3, iu9Var3, (byte) 24), qo6.M0(iu9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((ju9Var.f() ? 1 : 0) + (ju9Var.g() ? 1 : 0) + (ju9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final zc9 zc9Var = new zc9(uu9Var3, K, c8VarArr, (byte) 5);
                                if (ju9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749301, null), ju9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (ju9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749303, null), ju9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ju9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749300, null), ju9Var.v);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                k61 k61Var = n65Var.H;
                                if (k61Var == null) {
                                    k61Var = new k61(n65Var, (LinearLayout) n65Var.r.b, simpleMenuOverlay);
                                    n65Var.H = k61Var;
                                }
                                K.p = new sz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(k61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        n65Var.c(n65Var.s, 1);
                        return;
                    case 2:
                        n65Var.c(n65Var.t, 2);
                        return;
                    case 3:
                        n65Var.c(n65Var.u, 3);
                        return;
                    case 4:
                        n65Var.c(n65Var.v, 4);
                        return;
                    case 5:
                        krd krdVar2 = n65Var.d;
                        FrameLayout frameLayout22 = n65Var.g;
                        uu9 uu9Var4 = n65Var.b;
                        if (!n65Var.m.hasFocus()) {
                            y66 K2 = y66.K(uu9Var4, frameLayout22);
                            K2.b(2131231662, qo6.M0(2131749606, null), new e65(n65Var, (byte) 2), false);
                            K2.b(2131232513, qo6.M0(2131749607, null), new e65(n65Var, (byte) 3), false);
                            na5 na5Var = n65Var.I;
                            if (na5Var == null) {
                                na5Var = new na5(n65Var.c, new m65(r1g.m(krdVar2)), krdVar2, an.M(6.0f));
                                n65Var.I = na5Var;
                            }
                            if (!na5Var.e(frameLayout22, n65Var.j, uu9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        n65Var.j();
                        n65Var.g();
                        an.x1(n65Var.m);
                        n65Var.f.a.j0();
                        return;
                    default:
                        int length = n65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = n65Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        an.x1(editTextBoldCursor2);
                        n65Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.u.b).setOnClickListener(new View.OnClickListener(this) {
            public final n65 b;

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
                n65 n65Var = this.b;
                switch (b) {
                    case 0:
                        uu9 uu9Var2 = n65Var.b;
                        w4b simpleMenuOverlay = uu9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) n65Var.r.b).isAttachedToWindow()) {
                            y66 K = y66.K(uu9Var2, (LinearLayout) n65Var.r.b);
                            final uu9 uu9Var3 = n65Var.f.a;
                            ju9 ju9Var = uu9Var3.d;
                            iu9 iu9Var = ju9Var.r;
                            iu9 iu9Var2 = iu9.b;
                            iu9[] iu9VarArr = {iu9.d, iu9Var2, iu9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                iu9 iu9Var3 = iu9VarArr[i2];
                                int i3 = i;
                                if (iu9Var != iu9Var3 && (iu9Var3 != iu9Var2 || iu9Var != iu9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new wg9(uu9Var3, iu9Var3, (byte) 24), qo6.M0(iu9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((ju9Var.f() ? 1 : 0) + (ju9Var.g() ? 1 : 0) + (ju9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final zc9 zc9Var = new zc9(uu9Var3, K, c8VarArr, (byte) 5);
                                if (ju9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749301, null), ju9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (ju9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749303, null), ju9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ju9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749300, null), ju9Var.v);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                k61 k61Var = n65Var.H;
                                if (k61Var == null) {
                                    k61Var = new k61(n65Var, (LinearLayout) n65Var.r.b, simpleMenuOverlay);
                                    n65Var.H = k61Var;
                                }
                                K.p = new sz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(k61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        n65Var.c(n65Var.s, 1);
                        return;
                    case 2:
                        n65Var.c(n65Var.t, 2);
                        return;
                    case 3:
                        n65Var.c(n65Var.u, 3);
                        return;
                    case 4:
                        n65Var.c(n65Var.v, 4);
                        return;
                    case 5:
                        krd krdVar2 = n65Var.d;
                        FrameLayout frameLayout22 = n65Var.g;
                        uu9 uu9Var4 = n65Var.b;
                        if (!n65Var.m.hasFocus()) {
                            y66 K2 = y66.K(uu9Var4, frameLayout22);
                            K2.b(2131231662, qo6.M0(2131749606, null), new e65(n65Var, (byte) 2), false);
                            K2.b(2131232513, qo6.M0(2131749607, null), new e65(n65Var, (byte) 3), false);
                            na5 na5Var = n65Var.I;
                            if (na5Var == null) {
                                na5Var = new na5(n65Var.c, new m65(r1g.m(krdVar2)), krdVar2, an.M(6.0f));
                                n65Var.I = na5Var;
                            }
                            if (!na5Var.e(frameLayout22, n65Var.j, uu9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        n65Var.j();
                        n65Var.g();
                        an.x1(n65Var.m);
                        n65Var.f.a.j0();
                        return;
                    default:
                        int length = n65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = n65Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        an.x1(editTextBoldCursor2);
                        n65Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.v.b).setOnClickListener(new View.OnClickListener(this) {
            public final n65 b;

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
                n65 n65Var = this.b;
                switch (b) {
                    case 0:
                        uu9 uu9Var2 = n65Var.b;
                        w4b simpleMenuOverlay = uu9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) n65Var.r.b).isAttachedToWindow()) {
                            y66 K = y66.K(uu9Var2, (LinearLayout) n65Var.r.b);
                            final uu9 uu9Var3 = n65Var.f.a;
                            ju9 ju9Var = uu9Var3.d;
                            iu9 iu9Var = ju9Var.r;
                            iu9 iu9Var2 = iu9.b;
                            iu9[] iu9VarArr = {iu9.d, iu9Var2, iu9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                iu9 iu9Var3 = iu9VarArr[i2];
                                int i3 = i;
                                if (iu9Var != iu9Var3 && (iu9Var3 != iu9Var2 || iu9Var != iu9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new wg9(uu9Var3, iu9Var3, (byte) 24), qo6.M0(iu9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((ju9Var.f() ? 1 : 0) + (ju9Var.g() ? 1 : 0) + (ju9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final zc9 zc9Var = new zc9(uu9Var3, K, c8VarArr, (byte) 5);
                                if (ju9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749301, null), ju9Var.u);
                                    c8VarArr[b4] = K.B();
                                }
                                if (ju9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749303, null), ju9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ju9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            zc9 zc9Var2 = zc9Var;
                                            uu9 uu9Var4 = uu9Var3;
                                            switch (b5) {
                                                case 0:
                                                    ju9 ju9Var2 = uu9Var4.d;
                                                    ju9Var2.u(ju9Var2.t, !ju9Var2.u, ju9Var2.v);
                                                    zc9Var2.run();
                                                    return;
                                                case 1:
                                                    ju9 ju9Var3 = uu9Var4.d;
                                                    ju9Var3.u(!ju9Var3.t, ju9Var3.u, ju9Var3.v);
                                                    zc9Var2.run();
                                                    return;
                                                default:
                                                    ju9 ju9Var4 = uu9Var4.d;
                                                    ju9Var4.u(ju9Var4.t, ju9Var4.u, !ju9Var4.v);
                                                    zc9Var2.run();
                                                    return;
                                            }
                                        }
                                    }, qo6.M0(2131749300, null), ju9Var.v);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                k61 k61Var = n65Var.H;
                                if (k61Var == null) {
                                    k61Var = new k61(n65Var, (LinearLayout) n65Var.r.b, simpleMenuOverlay);
                                    n65Var.H = k61Var;
                                }
                                K.p = new sz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(k61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        n65Var.c(n65Var.s, 1);
                        return;
                    case 2:
                        n65Var.c(n65Var.t, 2);
                        return;
                    case 3:
                        n65Var.c(n65Var.u, 3);
                        return;
                    case 4:
                        n65Var.c(n65Var.v, 4);
                        return;
                    case 5:
                        krd krdVar2 = n65Var.d;
                        FrameLayout frameLayout22 = n65Var.g;
                        uu9 uu9Var4 = n65Var.b;
                        if (!n65Var.m.hasFocus()) {
                            y66 K2 = y66.K(uu9Var4, frameLayout22);
                            K2.b(2131231662, qo6.M0(2131749606, null), new e65(n65Var, (byte) 2), false);
                            K2.b(2131232513, qo6.M0(2131749607, null), new e65(n65Var, (byte) 3), false);
                            na5 na5Var = n65Var.I;
                            if (na5Var == null) {
                                na5Var = new na5(n65Var.c, new m65(r1g.m(krdVar2)), krdVar2, an.M(6.0f));
                                n65Var.I = na5Var;
                            }
                            if (!na5Var.e(frameLayout22, n65Var.j, uu9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        n65Var.j();
                        n65Var.g();
                        an.x1(n65Var.m);
                        n65Var.f.a.j0();
                        return;
                    default:
                        int length = n65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = n65Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        an.x1(editTextBoldCursor2);
                        n65Var.g();
                        return;
                }
            }
        });
        m2.addView((LinearLayout) this.r.b, tzg.o(-2, 28));
        m2.addView((LinearLayout) this.s.b, tzg.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        l65 l65Var = new l65(parentActivity, (LinearLayout) this.t.b);
        this.w = l65Var;
        m2.addView(l65Var, tzg.o(-2, 28));
        m2.addView((LinearLayout) this.u.b, tzg.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        m2.addView((LinearLayout) this.v.b, tzg.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        horizontalScrollView.addView(m2, new FrameLayout.LayoutParams(-2, -1));
        frameLayout3.addView(horizontalScrollView, tzg.c(28.0f, -1));
        horizontalScrollView.setHorizontalFadingEdgeEnabled(true);
        horizontalScrollView.setFadingEdgeLength(an.M(32.0f));
        j65Var.addView(frameLayout3, tzg.k(0.0f, 4.0f, 6.0f, 0.0f, -1, 28));
        this.h = j65Var;
        this.x = new ju4(currentAccount);
        x65 x65Var = new x65(parentActivity, krdVar, zo4Var, go0Var, ceil);
        this.i = x65Var;
        x65Var.setVisibility(8);
        Objects.requireNonNull(st9Var);
        x65Var.x = new bp4(st9Var, (byte) 23);
        a();
        k();
    }

    public static TextView b(Context context, int i) {
        TextView k = de9.k(context, 1, 11.0f);
        k.setTypeface(an.o());
        k.setIncludeFontPadding(false);
        k.setSingleLine();
        k.setGravity(21);
        Drawable mutate = context.getResources().getDrawable(i).mutate();
        mutate.setBounds(0, 0, an.M(13.0f), an.M(13.0f));
        k.setCompoundDrawables(mutate, null, null, null);
        k.setCompoundDrawablePadding(an.M(2.0f));
        return k;
    }

    public static String d(String str, int i, String str2, String str3) {
        if (i <= 0) {
            return str;
        }
        if (i == 1 && str2 != null) {
            return str2;
        }
        return qo6.G(i, str3, new Object[0]);
    }

    public static t5f e(Context context, int i, String str, boolean z) {
        float f;
        float f2;
        t5f t5fVar = new t5f((byte) 6, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        if (i != 0) {
            f = 9.0f;
        } else {
            f = 11.0f;
        }
        int M = an.M(f);
        if (z) {
            f2 = 5.0f;
        } else {
            f2 = 10.0f;
        }
        linearLayout.setPadding(M, 0, an.M(f2), 0);
        if (i != 0) {
            ImageView l = kl4.l(context, i);
            l.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(l, tzg.t(16, 16, 16, 0, 0, 6, 0));
            t5fVar.c = l;
        }
        v65 v65Var = new v65(context);
        t5fVar.d = v65Var;
        v65Var.setTextSize(1, 14.0f);
        v65Var.setTypeface(an.o());
        v65Var.setText(str);
        linearLayout.addView(v65Var, tzg.r(-2, -2, 16));
        if (z) {
            ImageView imageView = new ImageView(context);
            k65 k65Var = new k65();
            t5fVar.e = k65Var;
            imageView.setImageDrawable(k65Var);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(imageView, tzg.t(18, 18, 16, 0, 0, 0, 0));
        }
        t5fVar.b = linearLayout;
        m6h.b(linearLayout, 0.03f, 1.2f);
        return t5fVar;
    }

    public final void a() {
        int i = ord.A6;
        krd krdVar = this.d;
        int u0 = ord.u0(i, krdVar);
        int u02 = ord.u0(ord.s6, krdVar);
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
            editTextBoldCursor.setCursorColor(ord.u0(ord.xi, krdVar));
        }
        TextView textView3 = this.n;
        if (textView3 != null) {
            textView3.setTextColor(u0);
            textView3.setBackground(new LayerDrawable(new Drawable[]{ord.Z(an.M(12.0f), ord.q1(0.06f, u0)), ord.W(ord.q1(0.1f, u0), an.M(12.0f), an.M(12.0f))}));
        }
        ImageView imageView2 = this.o;
        if (imageView2 != null) {
            this.q = u02;
            imageView2.setBackground(new InsetDrawable((Drawable) ord.d0(ord.q1(0.1f, u0), 1, -1), an.M(18.66f), 0, an.M(6.0f), 0));
            imageView2.invalidate();
        }
        t5f[] t5fVarArr = {this.r, this.s, this.t, this.u, this.v};
        int i2 = 0;
        for (int i3 = 5; i2 < i3; i3 = 5) {
            t5f t5fVar = t5fVarArr[i2];
            if (t5fVar != null) {
                ((LinearLayout) t5fVar.b).setBackground(new LayerDrawable(new Drawable[]{ord.Z(an.M(14.0f), ord.q1(0.06f, u0)), ord.W(ord.q1(0.1f, u0), an.M(14.0f), an.M(14.0f))}));
                ImageView imageView3 = (ImageView) t5fVar.c;
                if (imageView3 != null) {
                    imageView3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ((v65) t5fVar.d).setTextColor(u0);
                k65 k65Var = (k65) t5fVar.e;
                if (k65Var != null) {
                    Paint paint = k65Var.a;
                    if (paint.getColor() != u0) {
                        paint.setColor(u0);
                        k65Var.invalidateSelf();
                    }
                }
            }
            i2++;
        }
        x65 x65Var = this.i;
        if (x65Var != null) {
            w65 w65Var = x65Var.n;
            int i4 = ord.A6;
            krd krdVar2 = x65Var.d;
            x65Var.e = ord.u0(i4, krdVar2);
            int u03 = ord.u0(ord.s6, krdVar2);
            x65Var.f = u03;
            x65Var.h.setTextColor(u03);
            for (int i5 = 0; i5 < w65Var.getChildCount(); i5++) {
                View childAt = w65Var.getChildAt(i5);
                if (childAt instanceof ViewGroup) {
                    childAt.setBackground(x65Var.b());
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                        if (viewGroup.getChildAt(i6) instanceof TextView) {
                            ((TextView) viewGroup.getChildAt(i6)).setTextColor(x65Var.e);
                        }
                    }
                }
            }
        }
    }

    public final void c(t5f t5fVar, int i) {
        if (this.b.getParentActivity() == null) {
            return;
        }
        this.G = t5fVar;
        uu9 uu9Var = this.f.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        uu9Var.w0(3);
                    }
                } else {
                    uu9Var.w0(2);
                }
            } else {
                uu9Var.y0();
            }
        } else {
            uu9Var.x0();
        }
        this.G = null;
    }

    public final void f() {
        String trim;
        an.r(this.J);
        String str = this.y;
        if (str == null) {
            trim = "";
        } else {
            trim = str.trim();
        }
        uu9 uu9Var = this.f.a;
        uu9Var.O = null;
        uu9Var.Q = null;
        uu9Var.d.v(trim);
        uu9Var.H0();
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
        ArrayList arrayList = sgb.v(this.e, false).H;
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
                ju4 ju4Var = this.x;
                if (h != null) {
                    ju4Var.e(h.title);
                    ju4Var.a(h.id);
                    return;
                }
                ju4Var.getClass();
                String replace = trim.trim().replace('\n', ' ');
                if (!replace.isEmpty()) {
                    ArrayList d = ju4Var.d();
                    for (int size = d.size() - 1; size >= 0; size--) {
                        if (((String) d.get(size)).equalsIgnoreCase(replace)) {
                            d.remove(size);
                        }
                    }
                    d.add(0, replace);
                    while (d.size() > 10) {
                        kl4.v(1, d);
                    }
                    ju4Var.a.edit().putString("market_search_recent", TextUtils.join("\n", d)).apply();
                }
            }
        }
    }

    public final void j() {
        e65 e65Var = this.J;
        an.r(e65Var);
        this.y = "";
        EditTextBoldCursor editTextBoldCursor = this.m;
        if (!editTextBoldCursor.getText().toString().equals(this.y)) {
            editTextBoldCursor.setText(this.y);
            an.r(e65Var);
        }
    }

    public final void k() {
        String str;
        int i = this.e;
        sgb v = sgb.v(i, false);
        sgb v2 = sgb.v(i, true);
        if (!v.e) {
            str = "…";
        } else {
            str = qo6.E(v.m().amount, ',');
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
            this.n.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(d93.h).withEndAction(null).start();
            return;
        }
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(200L).setInterpolator(d93.h).withEndAction(new e65(this, (byte) 0)).start();
    }

    public final void m() {
        x65 x65Var;
        byte b;
        x65 x65Var2;
        HashMap hashMap;
        LinearLayout a;
        vg0 vg0Var;
        String lowerCase;
        TL_stars.StarGift starGift;
        EditTextBoldCursor editTextBoldCursor = this.m;
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean z = false;
        x65 x65Var3 = this.i;
        if (hasFocus) {
            boolean z2 = this.A;
            String obj = editTextBoldCursor.getText().toString();
            ArrayList arrayList = new ArrayList();
            ju4 ju4Var = this.x;
            ju4Var.getClass();
            ArrayList arrayList2 = new ArrayList(ju4Var.b().entrySet());
            Collections.sort(arrayList2, new v43((byte) 23));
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
                    ?? r15 = sgb.v(this.e, z).H;
                    int size3 = r15.size();
                    int i4 = z;
                    while (true) {
                        if (i4 < size3) {
                            Object obj4 = r15.get(i4);
                            int i5 = i4 + 1;
                            starGift = (TL_stars.StarGift) obj4;
                            x65Var2 = x65Var3;
                            if (starGift != null && starGift.id == longValue) {
                                break;
                            }
                            x65Var3 = x65Var2;
                            i4 = i5;
                        } else {
                            x65Var2 = x65Var3;
                            starGift = null;
                            break;
                        }
                    }
                    if (starGift != null) {
                        i2++;
                        if (i2 > 3) {
                            break;
                        } else if (tvg.b(starGift.title, obj)) {
                            ?? obj5 = new Object();
                            obj5.a = starGift.id;
                            obj5.b = starGift.title;
                            obj5.c = starGift.getDocument();
                            arrayList.add(obj5);
                        }
                    }
                    x65Var3 = x65Var2;
                    z = false;
                } else {
                    x65Var2 = x65Var3;
                    break;
                }
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList d = ju4Var.d();
            int size4 = d.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj6 = d.get(i6);
                i6++;
                String str = (String) obj6;
                if (h(str) == null && tvg.b(str, obj)) {
                    arrayList4.add(str);
                }
            }
            x65Var = x65Var2;
            ?? r1 = x65Var.n;
            ArrayList arrayList5 = new ArrayList();
            HashMap hashMap2 = new HashMap();
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj7 = arrayList.get(i7);
                i7++;
                u65 u65Var = (u65) obj7;
                if (arrayList5.size() >= 10) {
                    break;
                }
                String str2 = "c" + u65Var.a;
                arrayList5.add(str2);
                hashMap2.put(str2, u65Var);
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
                        view.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setStartDelay(0L).setDuration(140L).setInterpolator(d93.i).withEndAction(new en4(r1, view, (byte) 22)).start();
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
                    if (obj9 instanceof u65) {
                        u65 u65Var2 = (u65) obj9;
                        a = x65Var.a();
                        a.setPadding(an.M(5.0f), 0, an.M(12.0f), 0);
                        vg0 vg0Var2 = new vg0(x65Var.getContext());
                        vg0Var2.getImageReceiver().L(0);
                        TLRPC.Document document = u65Var2.c;
                        if (document != null) {
                            hashMap = hashMap3;
                            vg0Var2.k(oz5.b(document), "20_20_firstframe", oz5.c(hk4.y(document.thumbs, an.M(20.0f), false, null, false), document), "20_20", bw3.f(document, ord.U6, 0.3f, null), document);
                            vg0Var = vg0Var2;
                        } else {
                            hashMap = hashMap3;
                            vg0Var = vg0Var2;
                        }
                        a.addView(vg0Var, tzg.t(20, 20, 16, 0, 0, 5, 0));
                        a.addView(x65Var.c(u65Var2.b), tzg.r(-2, -2, 16));
                        a.setOnClickListener(new qk3(x65Var, u65Var2, (byte) 22));
                        a.setOnLongClickListener(new u0(x65Var, u65Var2, (byte) 3));
                        a.setContentDescription(u65Var2.b);
                    } else {
                        hashMap = hashMap3;
                        String str5 = (String) obj9;
                        a = x65Var.a();
                        a.addView(x65Var.c(str5), tzg.r(-2, -2, 16));
                        a.setOnClickListener(new qk3(x65Var, str5, (byte) 21));
                        a.setOnLongClickListener(new u0(x65Var, str5, (byte) 2));
                        a.setContentDescription(str5);
                    }
                    a.setTag(str4);
                    r1.addView(a, Math.min(i10, r1.getChildCount()));
                    if (z2) {
                        a.setAlpha(0.0f);
                        a.setScaleX(0.7f);
                        a.setScaleY(0.7f);
                        a.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(60L).setDuration(220L).setInterpolator((d93) r1.d).start();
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
            x65Var.r = z2;
            hasFocus = !arrayList5.isEmpty();
        } else {
            x65Var = x65Var3;
            b = 1;
        }
        if (hasFocus == this.A) {
            return;
        }
        this.A = hasFocus;
        x65Var.animate().cancel();
        if (hasFocus) {
            this.f.a.F0();
            x65Var.setVisibility(0);
            x65Var.setAlpha(0.0f);
            x65Var.setPivotY(0.0f);
            x65Var.setPivotX(x65Var.getWidth() / 2.0f);
            x65Var.setScaleX(0.96f);
            x65Var.setScaleY(0.96f);
            x65Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(d93.h).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final n65 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b2 = r2;
                    n65 n65Var = this.b;
                    switch (b2) {
                        case 0:
                            n65Var.f.a.F0();
                            return;
                        default:
                            n65Var.f.a.F0();
                            return;
                    }
                }
            }).withEndAction(null).start();
            return;
        }
        final byte b2 = b;
        x65Var.animate().alpha(0.0f).scaleX(0.97f).scaleY(0.97f).setDuration(150L).setInterpolator(d93.g).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final n65 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b22 = b2;
                n65 n65Var = this.b;
                switch (b22) {
                    case 0:
                        n65Var.f.a.F0();
                        return;
                    default:
                        n65Var.f.a.F0();
                        return;
                }
            }
        }).withEndAction(new e65(this, (byte) 4)).start();
    }
}
