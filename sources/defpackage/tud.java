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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class tud extends e implements a38 {
    public String H;
    public rud I;
    public boolean J;
    public SpannableStringBuilder K;
    public final boolean L;
    public final nrd M;
    public final mrd N;
    public final TLRPC.TL_theme O;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public t7 c;
    public xod d;
    public xod e;
    public oud f;
    public fqd h;
    public xod n;
    public df r;
    public or5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public tud(nrd nrdVar, mrd mrdVar, boolean z) {
        super(null);
        TLRPC.TL_theme tL_theme;
        int i;
        this.M = nrdVar;
        this.N = mrdVar;
        if (mrdVar != null) {
            tL_theme = mrdVar.r;
        } else {
            tL_theme = nrdVar.J;
        }
        this.O = tL_theme;
        if (mrdVar != null) {
            i = mrdVar.t;
        } else {
            i = nrdVar.I;
        }
        this.currentAccount = i;
        this.L = z;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.dd));
        hashSet.add(Integer.valueOf(ord.xb));
        hashSet.add(Integer.valueOf(ord.wb));
        hashSet.add(Integer.valueOf(ord.vb));
        hashSet.add(Integer.valueOf(ord.ub));
        hashSet.add(Integer.valueOf(ord.nb));
        hashSet.add(Integer.valueOf(ord.mb));
        hashSet.add(Integer.valueOf(ord.qb));
        hashSet.add(Integer.valueOf(ord.pb));
        hashSet.add(Integer.valueOf(ord.ob));
        hashSet.add(Integer.valueOf(ord.lb));
        hashSet.add(Integer.valueOf(ord.na));
        hashSet.add(Integer.valueOf(ord.Oc));
        hashSet.add(Integer.valueOf(ord.la));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.q6));
        hashSet.add(Integer.valueOf(ord.z6));
        hashSet.add(Integer.valueOf(ord.j7));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.L;
        if (z) {
            aVar.setTitle(qo6.M0(2131747886, null));
        } else {
            aVar.setTitle(qo6.M0(2131751141, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 20));
        this.c = this.actionBar.y().d(1, qo6.M0(2131751277, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        qsd.h(ord.U6, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new q72((byte) 25));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i2 = ord.X5;
        qsd.h(i2, null, linearLayout4);
        linearLayout2.addView(this.x, tzg.o(-1, -2));
        or5 or5Var = new or5(context, 23);
        this.s = or5Var;
        or5Var.setText(qo6.M0(2131748839, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i3 = ord.B6;
        qsd.D(editTextBoldCursor2, i3, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i4 = ord.A6;
        qsd.X(editTextBoldCursor3, i4, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        EditTextBoldCursor editTextBoldCursor4 = this.b;
        if (qo6.a0) {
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
        this.b.setHint(qo6.M0(2131743625, null));
        qsd.v(this.b, i4, null);
        this.b.setCursorSize(an.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, tzg.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final tud b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                tud tudVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        an.x1(tudVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = tudVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.x.addView(new y7e(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, tzg.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor5;
        editTextBoldCursor5.setText(getMessagesController().S2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        qsd.D(this.w, i3, null);
        qsd.X(this.w, i4, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, tzg.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor6;
        editTextBoldCursor6.setTextSize(1, 18.0f);
        qsd.D(this.a, i3, null);
        qsd.X(this.a, i4, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(qo6.M0(2131745057, null));
        qsd.v(this.a, i4, null);
        this.a.setCursorSize(an.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, tzg.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final tud b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                tud tudVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        an.x1(tudVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = tudVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.a.addTextChangedListener(new is6(this, (byte) 22));
        if (z) {
            this.a.setOnFocusChangeListener(new lv0(this, (byte) 19));
        }
        xod xodVar = new xod(context);
        this.e = xodVar;
        int i5 = ord.V6;
        qsd.Z(xodVar, context, 2131231239, i5);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, tzg.o(-1, -2));
        xod xodVar2 = new xod(context);
        this.d = xodVar2;
        xodVar2.getTextView().setMovementMethod(new wm((byte) 3));
        qsd.C(this.d.getTextView(), ord.E6, null);
        xod xodVar3 = this.d;
        if (z) {
            xodVar3.setText(an.X2(qo6.M0(2131743634, null)));
        } else {
            SpannableStringBuilder X2 = an.X2(qo6.M0(2131743593, null));
            this.K = X2;
            xodVar3.setText(X2);
        }
        linearLayout2.addView(this.d, tzg.o(-1, -2));
        xod xodVar4 = this.d;
        if (z) {
            qsd.Z(xodVar4, context, 2131231238, i5);
            oud oudVar = new oud(context, this.parentLayout, 1);
            this.f = oudVar;
            linearLayout2.addView(oudVar, tzg.o(-1, -2));
            fqd fqdVar = new fqd(context);
            this.h = fqdVar;
            e4a L0 = ord.L0(true);
            msd M = qsd.M(i2);
            msd M2 = qsd.M(ord.c6);
            fqdVar.setBackground(L0);
            qsd.j(fqdVar, L0, M, M2, null);
            this.h.b(qo6.M0(2131743248, null), false);
            linearLayout2.addView(this.h, tzg.o(-1, -2));
            this.h.setOnClickListener(new tld(this, context, (byte) 4));
            xod xodVar5 = new xod(context);
            this.n = xodVar5;
            xodVar5.setText(an.X2(qo6.M0(2131743247, null)));
            qsd.Z(this.n, context, 2131231239, i5);
            linearLayout2.addView(this.n, tzg.o(-1, -2));
        } else {
            qsd.Z(xodVar4, context, 2131231239, i5);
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
        df dfVar;
        df dfVar2;
        int i3 = e38.N2;
        mrd mrdVar = this.N;
        nrd nrdVar = this.M;
        if (i == i3) {
            nrd nrdVar2 = (nrd) objArr[0];
            mrd mrdVar2 = (mrd) objArr[1];
            if (nrdVar2 == nrdVar && mrdVar2 == mrdVar && (dfVar2 = this.r) != null) {
                try {
                    dfVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                ord.q(nrdVar, true, false);
                finishFragment();
            }
        } else if (i == e38.O2) {
            nrd nrdVar3 = (nrd) objArr[0];
            mrd mrdVar3 = (mrd) objArr[1];
            if (nrdVar3 == nrdVar && mrdVar3 == mrdVar && (dfVar = this.r) != null) {
                try {
                    dfVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.e6));
        arrayList.add(new ssd(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.f6));
        arrayList.add(new ssd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Pc));
        arrayList.add(new ssd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Qc));
        arrayList.add(new ssd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Fd));
        arrayList.add(new ssd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Lb));
        arrayList.add(new ssd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Hd));
        arrayList.add(new ssd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Nb));
        arrayList.add(new ssd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Jd));
        arrayList.add(new ssd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Ob));
        arrayList.add(new ssd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Ld));
        arrayList.add(new ssd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Qb));
        arrayList.add(new ssd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Yd));
        arrayList.add(new ssd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.dc));
        arrayList.add(new ssd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Zd));
        arrayList.add(new ssd(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Yb));
        return arrayList;
    }

    public final boolean h0(String str, boolean z) {
        rud rudVar = this.I;
        if (rudVar != null) {
            an.r(rudVar);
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
                            dl.r0(this, qo6.M0(2131743639, null), qo6.M0(2131745058, null), null);
                            return false;
                        }
                        n0(ord.j7, qo6.M0(2131745058, null));
                        return false;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        if (z) {
                            dl.r0(this, qo6.M0(2131743639, null), qo6.M0(2131745061, null), null);
                            return false;
                        }
                        n0(ord.j7, qo6.M0(2131745061, null));
                        return false;
                    }
                }
            } else {
                n0(ord.j7, qo6.M0(2131745061, null));
                return false;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 64) {
                if (z) {
                    dl.r0(this, qo6.M0(2131743639, null), qo6.M0(2131745060, null), null);
                    return false;
                }
                n0(ord.j7, qo6.M0(2131745060, null));
                return false;
            }
            if (!z) {
                TLRPC.TL_theme tL_theme = this.O;
                if (str.equals((tL_theme == null || (r11 = tL_theme.slug) == null) ? "" : "")) {
                    n0(ord.q6, qo6.a0("SetUrlAvailable", null, 2131745064, str));
                    return true;
                }
                n0(ord.z6, qo6.M0(2131745063, null));
                this.H = str;
                rud rudVar2 = new rud(this, str, (byte) 0);
                this.I = rudVar2;
                an.i3(rudVar2, 300L);
            }
            return true;
        } else if (z) {
            dl.r0(this, qo6.M0(2131743639, null), qo6.M0(2131745059, null), null);
            return false;
        } else {
            n0(ord.j7, qo6.M0(2131745059, null));
            return false;
        }
    }

    public final void i0(String str) {
        ?? tLMethod = new TLMethod();
        tLMethod.slug = str;
        tLMethod.title = "";
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new x3b(this, str, (byte) 18), 2);
    }

    public final void j0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            mk4.g(e, true);
        }
        ord.I1(this.M, this.N, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    public final void k0(TLRPC.TL_error tL_error, hvc hvcVar) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            mk4.g(e, true);
        }
        dl.c0(this.currentAccount, tL_error, this, hvcVar, new Object[0]);
    }

    public final void l0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void m0() {
        if (!h0(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            dl.r0(this, qo6.M0(2131743639, null), qo6.M0(2131743626, null), null);
            return;
        }
        boolean z = this.L;
        TLRPC.TL_theme tL_theme = this.O;
        if (z) {
            String str = tL_theme.title;
            df dfVar = new df(3, null, getParentActivity());
            this.r = dfVar;
            dfVar.setOnCancelListener(new Object());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            nrd nrdVar = this.M;
            nrdVar.a = obj;
            nrdVar.J.slug = this.a.getText().toString();
            ord.w1(nrdVar, true, true, true);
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
        this.r = new df(3, null, getParentActivity());
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLObject.id = tL_theme.id;
        tLObject.access_hash = tL_theme.access_hash;
        tLMethod.theme = tLObject;
        tLMethod.format = "android";
        tLMethod.slug = obj2;
        tLMethod.title = obj3;
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new x3b(this, tLMethod, (byte) 19), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new xv0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void n0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        xod xodVar = this.e;
        boolean z = this.L;
        if (isEmpty) {
            xodVar.setVisibility(8);
            xod xodVar2 = this.d;
            if (z) {
                qsd.Z(xodVar2, getParentActivity(), 2131231238, ord.V6);
                return;
            } else {
                qsd.Z(xodVar2, getParentActivity(), 2131231239, ord.V6);
                return;
            }
        }
        xodVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        xod xodVar3 = this.d;
        if (z) {
            qsd.Z(xodVar3, getParentActivity(), 2131231240, ord.V6);
        } else {
            xodVar3.setBackgroundDrawable(null);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, e38.N2);
        getNotificationCenter().b(this, e38.O2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, e38.N2);
        getNotificationCenter().n(this, e38.O2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!kq7.g1().getBoolean("view_animations", true) && this.L) {
            this.a.requestFocus();
            an.J3(this.a);
        }
        an.a3(getParentActivity(), this.classGuid);
        an.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                qsd.l(editTextBoldCursor, 30, ord.A6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                qsd.l(editTextBoldCursor2, 30, ord.A6, null);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !this.L) {
            this.a.requestFocus();
            an.J3(this.a);
        }
    }
}
