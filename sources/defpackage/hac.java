package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_createTheme;
import org.telegram.tlgen.TLMethod_account_updateTheme;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hac extends e implements r28 {
    public String H;
    public epb I;
    public boolean J;
    public SpannableStringBuilder K;
    public final boolean L;
    public final c7c M;
    public final b7c N;
    public final TLRPC.TL_theme O;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public t7 c;
    public m4c d;
    public m4c e;
    public dac f;
    public u5c h;
    public m4c n;
    public ef r;
    public tr5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public hac(c7c c7cVar, b7c b7cVar, boolean z) {
        super(null);
        TLRPC.TL_theme tL_theme;
        int i;
        this.M = c7cVar;
        this.N = b7cVar;
        if (b7cVar != null) {
            tL_theme = b7cVar.r;
        } else {
            tL_theme = c7cVar.J;
        }
        this.O = tL_theme;
        if (b7cVar != null) {
            i = b7cVar.t;
        } else {
            i = c7cVar.I;
        }
        this.currentAccount = i;
        this.L = z;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.dd));
        hashSet.add(Integer.valueOf(d7c.xb));
        hashSet.add(Integer.valueOf(d7c.wb));
        hashSet.add(Integer.valueOf(d7c.vb));
        hashSet.add(Integer.valueOf(d7c.ub));
        hashSet.add(Integer.valueOf(d7c.nb));
        hashSet.add(Integer.valueOf(d7c.mb));
        hashSet.add(Integer.valueOf(d7c.qb));
        hashSet.add(Integer.valueOf(d7c.pb));
        hashSet.add(Integer.valueOf(d7c.ob));
        hashSet.add(Integer.valueOf(d7c.lb));
        hashSet.add(Integer.valueOf(d7c.na));
        hashSet.add(Integer.valueOf(d7c.Oc));
        hashSet.add(Integer.valueOf(d7c.la));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.q6));
        hashSet.add(Integer.valueOf(d7c.z6));
        hashSet.add(Integer.valueOf(d7c.j7));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.L;
        if (z) {
            aVar.setTitle(uo6.M0(2131747886, null));
        } else {
            aVar.setTitle(uo6.M0(2131751141, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 19));
        this.c = this.actionBar.z().d(1, uo6.M0(2131751277, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        f8c.h(d7c.U6, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new v72((byte) 25));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i2 = d7c.X5;
        f8c.h(i2, null, linearLayout4);
        linearLayout2.addView(this.x, eff.o(-1, -2));
        tr5 tr5Var = new tr5(context, 23);
        this.s = tr5Var;
        tr5Var.setText(uo6.M0(2131748839, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i3 = d7c.B6;
        f8c.D(editTextBoldCursor2, i3, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i4 = d7c.A6;
        f8c.X(editTextBoldCursor3, i4, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        EditTextBoldCursor editTextBoldCursor4 = this.b;
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor4.setGravity(i | 16);
        this.b.setBackgroundDrawable(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(128)});
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(uo6.M0(2131743625, null));
        f8c.v(this.b, i4, null);
        this.b.setCursorSize(cn.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, eff.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final hac b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                hac hacVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        cn.x1(hacVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = hacVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.x.addView(new mnc(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, eff.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor5;
        editTextBoldCursor5.setText(getMessagesController().S2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        f8c.D(this.w, i3, null);
        f8c.X(this.w, i4, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, eff.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor6;
        editTextBoldCursor6.setTextSize(1, 18.0f);
        f8c.D(this.a, i3, null);
        f8c.X(this.a, i4, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(uo6.M0(2131745057, null));
        f8c.v(this.a, i4, null);
        this.a.setCursorSize(cn.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, eff.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final hac b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                hac hacVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        cn.x1(hacVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = hacVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.a.addTextChangedListener(new ms6(this, (byte) 21));
        if (z) {
            this.a.setOnFocusChangeListener(new pv0(this, (byte) 19));
        }
        m4c m4cVar = new m4c(context);
        this.e = m4cVar;
        int i5 = d7c.V6;
        f8c.Z(m4cVar, context, 2131231239, i5);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, eff.o(-1, -2));
        m4c m4cVar2 = new m4c(context);
        this.d = m4cVar2;
        m4cVar2.getTextView().setMovementMethod(new ym((byte) 3));
        f8c.C(this.d.getTextView(), d7c.E6, null);
        m4c m4cVar3 = this.d;
        if (z) {
            m4cVar3.setText(cn.W2(uo6.M0(2131743634, null)));
        } else {
            SpannableStringBuilder W2 = cn.W2(uo6.M0(2131743593, null));
            this.K = W2;
            m4cVar3.setText(W2);
        }
        linearLayout2.addView(this.d, eff.o(-1, -2));
        m4c m4cVar4 = this.d;
        if (z) {
            f8c.Z(m4cVar4, context, 2131231238, i5);
            dac dacVar = new dac(context, this.parentLayout, 1);
            this.f = dacVar;
            linearLayout2.addView(dacVar, eff.o(-1, -2));
            u5c u5cVar = new u5c(context);
            this.h = u5cVar;
            k3a L0 = d7c.L0(true);
            b8c M = f8c.M(i2);
            b8c M2 = f8c.M(d7c.c6);
            u5cVar.setBackground(L0);
            f8c.j(u5cVar, L0, M, M2, null);
            this.h.b(uo6.M0(2131743248, null), false);
            linearLayout2.addView(this.h, eff.o(-1, -2));
            this.h.setOnClickListener(new i1c(this, context, (byte) 4));
            m4c m4cVar5 = new m4c(context);
            this.n = m4cVar5;
            m4cVar5.setText(cn.W2(uo6.M0(2131743247, null)));
            f8c.Z(this.n, context, 2131231239, i5);
            linearLayout2.addView(this.n, eff.o(-1, -2));
        } else {
            f8c.Z(m4cVar4, context, 2131231239, i5);
        }
        TLRPC.TL_theme tL_theme = this.O;
        if (tL_theme != null) {
            this.J = true;
            this.b.setText(tL_theme.title);
            EditTextBoldCursor editTextBoldCursor7 = this.b;
            editTextBoldCursor7.setSelection(editTextBoldCursor7.length());
            this.a.setText(tL_theme.slug);
            EditTextBoldCursor editTextBoldCursor8 = this.a;
            editTextBoldCursor8.setSelection(editTextBoldCursor8.length());
            this.J = false;
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ef efVar;
        ef efVar2;
        int i3 = v28.N2;
        b7c b7cVar = this.N;
        c7c c7cVar = this.M;
        if (i == i3) {
            c7c c7cVar2 = (c7c) objArr[0];
            b7c b7cVar2 = (b7c) objArr[1];
            if (c7cVar2 == c7cVar && b7cVar2 == b7cVar && (efVar2 = this.r) != null) {
                try {
                    efVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                d7c.q(c7cVar, true, false);
                finishFragment();
            }
        } else if (i == v28.O2) {
            c7c c7cVar3 = (c7c) objArr[0];
            b7c b7cVar3 = (b7c) objArr[1];
            if (c7cVar3 == c7cVar && b7cVar3 == b7cVar && (efVar = this.r) != null) {
                try {
                    efVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
            }
        }
    }

    public final boolean g0(String str, boolean z) {
        epb epbVar = this.I;
        if (epbVar != null) {
            cn.r(epbVar);
            this.I = null;
            this.H = null;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            }
        }
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (i == 0 && charAt >= '0' && charAt <= '9') {
                        if (z) {
                            el.r0(this, uo6.M0(2131743639, null), uo6.M0(2131745058, null), null);
                            return false;
                        }
                        m0(d7c.j7, uo6.M0(2131745058, null));
                        return false;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        if (z) {
                            el.r0(this, uo6.M0(2131743639, null), uo6.M0(2131745061, null), null);
                            return false;
                        }
                        m0(d7c.j7, uo6.M0(2131745061, null));
                        return false;
                    }
                }
            } else {
                m0(d7c.j7, uo6.M0(2131745061, null));
                return false;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 64) {
                if (z) {
                    el.r0(this, uo6.M0(2131743639, null), uo6.M0(2131745060, null), null);
                    return false;
                }
                m0(d7c.j7, uo6.M0(2131745060, null));
                return false;
            }
            if (!z) {
                TLRPC.TL_theme tL_theme = this.O;
                if (str.equals((tL_theme == null || (r11 = tL_theme.slug) == null) ? "" : "")) {
                    m0(d7c.q6, uo6.a0("SetUrlAvailable", null, 2131745064, str));
                    return true;
                }
                m0(d7c.z6, uo6.M0(2131745063, null));
                this.H = str;
                epb epbVar2 = new epb(this, str, (byte) 28);
                this.I = epbVar2;
                cn.h3(epbVar2, 300L);
            }
            return true;
        } else if (z) {
            el.r0(this, uo6.M0(2131743639, null), uo6.M0(2131745059, null), null);
            return false;
        } else {
            m0(d7c.j7, uo6.M0(2131745059, null));
            return false;
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.e6));
        arrayList.add(new h8c(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f6));
        arrayList.add(new h8c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Pc));
        arrayList.add(new h8c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Qc));
        arrayList.add(new h8c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Fd));
        arrayList.add(new h8c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Lb));
        arrayList.add(new h8c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Hd));
        arrayList.add(new h8c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Nb));
        arrayList.add(new h8c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Jd));
        arrayList.add(new h8c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Ob));
        arrayList.add(new h8c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Ld));
        arrayList.add(new h8c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Qb));
        arrayList.add(new h8c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Yd));
        arrayList.add(new h8c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.dc));
        arrayList.add(new h8c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Zd));
        arrayList.add(new h8c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Yb));
        return arrayList;
    }

    public final void h0(String str) {
        TLMethod_account_createTheme tLMethod_account_createTheme = new TLMethod_account_createTheme();
        tLMethod_account_createTheme.slug = str;
        tLMethod_account_createTheme.title = "";
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_createTheme, new g3b(this, str, (byte) 17), 2);
    }

    public final void i0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            rk4.g(e, true);
        }
        d7c.I1(this.M, this.N, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    public final void j0(TLRPC.TL_error tL_error, TLMethod_account_updateTheme tLMethod_account_updateTheme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            rk4.g(e, true);
        }
        el.c0(this.currentAccount, tL_error, this, tLMethod_account_updateTheme, new Object[0]);
    }

    public final void k0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void l0() {
        if (!g0(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            el.r0(this, uo6.M0(2131743639, null), uo6.M0(2131743626, null), null);
            return;
        }
        boolean z = this.L;
        TLRPC.TL_theme tL_theme = this.O;
        if (z) {
            String str = tL_theme.title;
            ef efVar = new ef(3, null, getParentActivity());
            this.r = efVar;
            efVar.setOnCancelListener(new Object());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            c7c c7cVar = this.M;
            c7cVar.a = obj;
            c7cVar.J.slug = this.a.getText().toString();
            d7c.w1(c7cVar, true, true, true);
            return;
        }
        String str2 = tL_theme.slug;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String str4 = tL_theme.title;
        if (str4 != null) {
            str3 = str4;
        }
        String obj2 = this.a.getText().toString();
        String obj3 = this.b.getText().toString();
        if (str2.equals(obj2) && str3.equals(obj3)) {
            finishFragment();
            return;
        }
        this.r = new ef(3, null, getParentActivity());
        TLMethod_account_updateTheme tLMethod_account_updateTheme = new TLMethod_account_updateTheme();
        TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
        tL_inputTheme.id = tL_theme.id;
        tL_inputTheme.access_hash = tL_theme.access_hash;
        tLMethod_account_updateTheme.theme = tL_inputTheme;
        tLMethod_account_updateTheme.format = "android";
        tLMethod_account_updateTheme.slug = obj2;
        tLMethod_account_updateTheme.title = obj3;
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_updateTheme, new g3b(this, tLMethod_account_updateTheme, (byte) 18), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new bw0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void m0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        m4c m4cVar = this.e;
        boolean z = this.L;
        if (isEmpty) {
            m4cVar.setVisibility(8);
            m4c m4cVar2 = this.d;
            if (z) {
                f8c.Z(m4cVar2, getParentActivity(), 2131231238, d7c.V6);
                return;
            } else {
                f8c.Z(m4cVar2, getParentActivity(), 2131231239, d7c.V6);
                return;
            }
        }
        m4cVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        m4c m4cVar3 = this.d;
        if (z) {
            f8c.Z(m4cVar3, getParentActivity(), 2131231240, d7c.V6);
        } else {
            m4cVar3.setBackgroundDrawable(null);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v28.N2);
        getNotificationCenter().b(this, v28.O2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v28.N2);
        getNotificationCenter().n(this, v28.O2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!cq7.g1().getBoolean("view_animations", true) && this.L) {
            this.a.requestFocus();
            cn.I3(this.a);
        }
        cn.Z2(getParentActivity(), this.classGuid);
        cn.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                f8c.l(editTextBoldCursor, 30, d7c.A6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                f8c.l(editTextBoldCursor2, 30, d7c.A6, null);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !this.L) {
            this.a.requestFocus();
            cn.I3(this.a);
        }
    }
}
