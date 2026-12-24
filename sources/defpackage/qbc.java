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
public final class qbc extends e implements f38 {
    public String H;
    public y9c I;
    public boolean J;
    public SpannableStringBuilder K;
    public final boolean L;
    public final k8c M;
    public final j8c N;
    public final TLRPC.TL_theme O;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public t7 c;
    public s5c d;
    public s5c e;
    public mbc f;
    public b7c h;
    public s5c n;
    public ef r;
    public xr5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public qbc(k8c k8cVar, j8c j8cVar, boolean z) {
        super(null);
        TLRPC.TL_theme tL_theme;
        int i;
        this.M = k8cVar;
        this.N = j8cVar;
        if (j8cVar != null) {
            tL_theme = j8cVar.r;
        } else {
            tL_theme = k8cVar.J;
        }
        this.O = tL_theme;
        if (j8cVar != null) {
            i = j8cVar.t;
        } else {
            i = k8cVar.I;
        }
        this.currentAccount = i;
        this.L = z;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.dd));
        hashSet.add(Integer.valueOf(l8c.xb));
        hashSet.add(Integer.valueOf(l8c.wb));
        hashSet.add(Integer.valueOf(l8c.vb));
        hashSet.add(Integer.valueOf(l8c.ub));
        hashSet.add(Integer.valueOf(l8c.nb));
        hashSet.add(Integer.valueOf(l8c.mb));
        hashSet.add(Integer.valueOf(l8c.qb));
        hashSet.add(Integer.valueOf(l8c.pb));
        hashSet.add(Integer.valueOf(l8c.ob));
        hashSet.add(Integer.valueOf(l8c.lb));
        hashSet.add(Integer.valueOf(l8c.na));
        hashSet.add(Integer.valueOf(l8c.Oc));
        hashSet.add(Integer.valueOf(l8c.la));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.q6));
        hashSet.add(Integer.valueOf(l8c.z6));
        hashSet.add(Integer.valueOf(l8c.j7));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.L;
        if (z) {
            aVar.setTitle(xo6.M0(2131747883, null));
        } else {
            aVar.setTitle(xo6.M0(2131751141, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 20));
        this.c = this.actionBar.y().d(1, xo6.M0(2131751277, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        n9c.h(l8c.U6, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new x72((byte) 25));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i2 = l8c.X5;
        n9c.h(i2, null, linearLayout4);
        linearLayout2.addView(this.x, mgf.o(-1, -2));
        xr5 xr5Var = new xr5(context, 23);
        this.s = xr5Var;
        xr5Var.setText(xo6.M0(2131748836, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i3 = l8c.B6;
        n9c.D(editTextBoldCursor2, i3, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i4 = l8c.A6;
        n9c.X(editTextBoldCursor3, i4, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        EditTextBoldCursor editTextBoldCursor4 = this.b;
        if (xo6.a0) {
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
        this.b.setHint(xo6.M0(2131743622, null));
        n9c.v(this.b, i4, null);
        this.b.setCursorSize(cn.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, mgf.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final qbc b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                qbc qbcVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        cn.x1(qbcVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = qbcVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.x.addView(new toc(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, mgf.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor5;
        editTextBoldCursor5.setText(getMessagesController().S2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        n9c.D(this.w, i3, null);
        n9c.X(this.w, i4, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, mgf.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor6;
        editTextBoldCursor6.setTextSize(1, 18.0f);
        n9c.D(this.a, i3, null);
        n9c.X(this.a, i4, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(xo6.M0(2131745054, null));
        n9c.v(this.a, i4, null);
        this.a.setCursorSize(cn.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, mgf.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final qbc b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                qbc qbcVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        cn.x1(qbcVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = qbcVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.a.addTextChangedListener(new os6(this, (byte) 21));
        if (z) {
            this.a.setOnFocusChangeListener(new qv0(this, (byte) 19));
        }
        s5c s5cVar = new s5c(context);
        this.e = s5cVar;
        int i5 = l8c.V6;
        n9c.Z(s5cVar, context, 2131231239, i5);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, mgf.o(-1, -2));
        s5c s5cVar2 = new s5c(context);
        this.d = s5cVar2;
        s5cVar2.getTextView().setMovementMethod(new ym((byte) 3));
        n9c.C(this.d.getTextView(), l8c.E6, null);
        s5c s5cVar3 = this.d;
        if (z) {
            s5cVar3.setText(cn.W2(xo6.M0(2131743631, null)));
        } else {
            SpannableStringBuilder W2 = cn.W2(xo6.M0(2131743590, null));
            this.K = W2;
            s5cVar3.setText(W2);
        }
        linearLayout2.addView(this.d, mgf.o(-1, -2));
        s5c s5cVar4 = this.d;
        if (z) {
            n9c.Z(s5cVar4, context, 2131231238, i5);
            mbc mbcVar = new mbc(context, this.parentLayout, 1);
            this.f = mbcVar;
            linearLayout2.addView(mbcVar, mgf.o(-1, -2));
            b7c b7cVar = new b7c(context);
            this.h = b7cVar;
            l4a L0 = l8c.L0(true);
            j9c M = n9c.M(i2);
            j9c M2 = n9c.M(l8c.c6);
            b7cVar.setBackground(L0);
            n9c.j(b7cVar, L0, M, M2, null);
            this.h.b(xo6.M0(2131743245, null), false);
            linearLayout2.addView(this.h, mgf.o(-1, -2));
            this.h.setOnClickListener(new o2c(this, context, (byte) 4));
            s5c s5cVar5 = new s5c(context);
            this.n = s5cVar5;
            s5cVar5.setText(cn.W2(xo6.M0(2131743244, null)));
            n9c.Z(this.n, context, 2131231239, i5);
            linearLayout2.addView(this.n, mgf.o(-1, -2));
        } else {
            n9c.Z(s5cVar4, context, 2131231239, i5);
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
        int i3 = j38.N2;
        j8c j8cVar = this.N;
        k8c k8cVar = this.M;
        if (i == i3) {
            k8c k8cVar2 = (k8c) objArr[0];
            j8c j8cVar2 = (j8c) objArr[1];
            if (k8cVar2 == k8cVar && j8cVar2 == j8cVar && (efVar2 = this.r) != null) {
                try {
                    efVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                l8c.q(k8cVar, true, false);
                finishFragment();
            }
        } else if (i == j38.O2) {
            k8c k8cVar3 = (k8c) objArr[0];
            j8c j8cVar3 = (j8c) objArr[1];
            if (k8cVar3 == k8cVar && j8cVar3 == j8cVar && (efVar = this.r) != null) {
                try {
                    efVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                }
            }
        }
    }

    public final boolean g0(String str, boolean z) {
        y9c y9cVar = this.I;
        if (y9cVar != null) {
            cn.r(y9cVar);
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
                            el.r0(this, xo6.M0(2131743636, null), xo6.M0(2131745055, null), null);
                            return false;
                        }
                        m0(l8c.j7, xo6.M0(2131745055, null));
                        return false;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        if (z) {
                            el.r0(this, xo6.M0(2131743636, null), xo6.M0(2131745058, null), null);
                            return false;
                        }
                        m0(l8c.j7, xo6.M0(2131745058, null));
                        return false;
                    }
                }
            } else {
                m0(l8c.j7, xo6.M0(2131745058, null));
                return false;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 64) {
                if (z) {
                    el.r0(this, xo6.M0(2131743636, null), xo6.M0(2131745057, null), null);
                    return false;
                }
                m0(l8c.j7, xo6.M0(2131745057, null));
                return false;
            }
            if (!z) {
                TLRPC.TL_theme tL_theme = this.O;
                if (str.equals((tL_theme == null || (r11 = tL_theme.slug) == null) ? "" : "")) {
                    m0(l8c.q6, xo6.a0("SetUrlAvailable", null, 2131745061, str));
                    return true;
                }
                m0(l8c.z6, xo6.M0(2131745060, null));
                this.H = str;
                y9c y9cVar2 = new y9c(this, str, (byte) 2);
                this.I = y9cVar2;
                cn.h3(y9cVar2, 300L);
            }
            return true;
        } else if (z) {
            el.r0(this, xo6.M0(2131743636, null), xo6.M0(2131745056, null), null);
            return false;
        } else {
            m0(l8c.j7, xo6.M0(2131745056, null));
            return false;
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.e6));
        arrayList.add(new p9c(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.f6));
        arrayList.add(new p9c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Pc));
        arrayList.add(new p9c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Qc));
        arrayList.add(new p9c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Fd));
        arrayList.add(new p9c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Lb));
        arrayList.add(new p9c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Hd));
        arrayList.add(new p9c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Nb));
        arrayList.add(new p9c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Jd));
        arrayList.add(new p9c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Ob));
        arrayList.add(new p9c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Ld));
        arrayList.add(new p9c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Qb));
        arrayList.add(new p9c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Yd));
        arrayList.add(new p9c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.dc));
        arrayList.add(new p9c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Zd));
        arrayList.add(new p9c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Yb));
        return arrayList;
    }

    public final void h0(String str) {
        TLMethod_account_createTheme tLMethod_account_createTheme = new TLMethod_account_createTheme();
        tLMethod_account_createTheme.slug = str;
        tLMethod_account_createTheme.title = "";
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_createTheme, new f4b(this, str, (byte) 18), 2);
    }

    public final void i0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            tk4.g(e, true);
        }
        l8c.I1(this.M, this.N, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    public final void j0(TLRPC.TL_error tL_error, TLMethod_account_updateTheme tLMethod_account_updateTheme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            tk4.g(e, true);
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
            el.r0(this, xo6.M0(2131743636, null), xo6.M0(2131743623, null), null);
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
            k8c k8cVar = this.M;
            k8cVar.a = obj;
            k8cVar.J.slug = this.a.getText().toString();
            l8c.w1(k8cVar, true, true, true);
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
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_updateTheme, new f4b(this, tLMethod_account_updateTheme, (byte) 19), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new cw0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void m0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        s5c s5cVar = this.e;
        boolean z = this.L;
        if (isEmpty) {
            s5cVar.setVisibility(8);
            s5c s5cVar2 = this.d;
            if (z) {
                n9c.Z(s5cVar2, getParentActivity(), 2131231238, l8c.V6);
                return;
            } else {
                n9c.Z(s5cVar2, getParentActivity(), 2131231239, l8c.V6);
                return;
            }
        }
        s5cVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        s5c s5cVar3 = this.d;
        if (z) {
            n9c.Z(s5cVar3, getParentActivity(), 2131231240, l8c.V6);
        } else {
            s5cVar3.setBackgroundDrawable(null);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, j38.N2);
        getNotificationCenter().b(this, j38.O2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, j38.N2);
        getNotificationCenter().n(this, j38.O2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!pq7.f1().getBoolean("view_animations", true) && this.L) {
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
                n9c.l(editTextBoldCursor, 30, l8c.A6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                n9c.l(editTextBoldCursor2, 30, l8c.A6, null);
            }
        } catch (Exception e) {
            tk4.g(e, true);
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
