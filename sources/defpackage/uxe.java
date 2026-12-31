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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class uxe extends e implements ss7 {
    public String H;
    public mwe I;
    public boolean J;
    public SpannableStringBuilder K;
    public final boolean L;
    public final zue M;
    public final yue N;
    public final c1d O;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public t7 c;
    public hse d;
    public hse e;
    public pxe f;
    public pte h;
    public hse n;
    public bf r;
    public xi5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public uxe(zue zueVar, yue yueVar, boolean z) {
        super(null);
        c1d c1dVar;
        int i;
        this.M = zueVar;
        this.N = yueVar;
        if (yueVar != null) {
            c1dVar = yueVar.r;
        } else {
            c1dVar = zueVar.J;
        }
        this.O = c1dVar;
        if (yueVar != null) {
            i = yueVar.t;
        } else {
            i = zueVar.I;
        }
        this.currentAccount = i;
        this.L = z;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.dd));
        hashSet.add(Integer.valueOf(ave.xb));
        hashSet.add(Integer.valueOf(ave.wb));
        hashSet.add(Integer.valueOf(ave.vb));
        hashSet.add(Integer.valueOf(ave.ub));
        hashSet.add(Integer.valueOf(ave.nb));
        hashSet.add(Integer.valueOf(ave.mb));
        hashSet.add(Integer.valueOf(ave.qb));
        hashSet.add(Integer.valueOf(ave.pb));
        hashSet.add(Integer.valueOf(ave.ob));
        hashSet.add(Integer.valueOf(ave.lb));
        hashSet.add(Integer.valueOf(ave.na));
        hashSet.add(Integer.valueOf(ave.Oc));
        hashSet.add(Integer.valueOf(ave.la));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.q6));
        hashSet.add(Integer.valueOf(ave.z6));
        hashSet.add(Integer.valueOf(ave.j7));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.L;
        if (z) {
            aVar.setTitle(rf6.M0(2131747853, null));
        } else {
            aVar.setTitle(rf6.M0(2131751141, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 27));
        this.c = this.actionBar.y().d(1, rf6.M0(2131751277, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        bwe.h(ave.U6, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new n42((byte) 25));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i2 = ave.X5;
        bwe.h(i2, null, linearLayout4);
        linearLayout2.addView(this.x, g2i.o(-1, -2));
        xi5 xi5Var = new xi5(context, 23);
        this.s = xi5Var;
        xi5Var.setText(rf6.M0(2131748839, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i3 = ave.B6;
        bwe.D(editTextBoldCursor2, i3, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i4 = ave.A6;
        bwe.X(editTextBoldCursor3, i4, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        EditTextBoldCursor editTextBoldCursor4 = this.b;
        if (rf6.a0) {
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
        this.b.setHint(rf6.M0(2131743589, null));
        bwe.v(this.b, i4, null);
        this.b.setCursorSize(pm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, g2i.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final uxe b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                uxe uxeVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        pm.x1(uxeVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = uxeVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.x.addView(new txe(context, (byte) 0), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, g2i.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor5;
        editTextBoldCursor5.setText(getMessagesController().S2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        bwe.D(this.w, i3, null);
        bwe.X(this.w, i4, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, g2i.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor6;
        editTextBoldCursor6.setTextSize(1, 18.0f);
        bwe.D(this.a, i3, null);
        bwe.X(this.a, i4, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(rf6.M0(2131745024, null));
        bwe.v(this.a, i4, null);
        this.a.setCursorSize(pm.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, g2i.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final uxe b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                uxe uxeVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        pm.x1(uxeVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = uxeVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.a.addTextChangedListener(new yhb(this, (byte) 2));
        if (z) {
            this.a.setOnFocusChangeListener(new au0(this, (byte) 19));
        }
        hse hseVar = new hse(context);
        this.e = hseVar;
        int i5 = ave.V6;
        bwe.Z(hseVar, context, 2131231239, i5);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, g2i.o(-1, -2));
        hse hseVar2 = new hse(context);
        this.d = hseVar2;
        hseVar2.getTextView().setMovementMethod(new lm((byte) 3));
        bwe.C(this.d.getTextView(), ave.E6, null);
        hse hseVar3 = this.d;
        if (z) {
            hseVar3.setText(pm.X2(rf6.M0(2131743598, null)));
        } else {
            SpannableStringBuilder X2 = pm.X2(rf6.M0(2131743557, null));
            this.K = X2;
            hseVar3.setText(X2);
        }
        linearLayout2.addView(this.d, g2i.o(-1, -2));
        hse hseVar4 = this.d;
        if (z) {
            bwe.Z(hseVar4, context, 2131231238, i5);
            pxe pxeVar = new pxe(context, this.parentLayout, 1);
            this.f = pxeVar;
            linearLayout2.addView(pxeVar, g2i.o(-1, -2));
            pte pteVar = new pte(context);
            this.h = pteVar;
            rq9 L0 = ave.L0(true);
            xve M = bwe.M(i2);
            xve M2 = bwe.M(ave.c6);
            pteVar.setBackground(L0);
            bwe.j(pteVar, L0, M, M2, null);
            this.h.b(rf6.M0(2131743212, null), false);
            linearLayout2.addView(this.h, g2i.o(-1, -2));
            this.h.setOnClickListener(new kpe(this, context, (byte) 3));
            hse hseVar5 = new hse(context);
            this.n = hseVar5;
            hseVar5.setText(pm.X2(rf6.M0(2131743211, null)));
            bwe.Z(this.n, context, 2131231239, i5);
            linearLayout2.addView(this.n, g2i.o(-1, -2));
        } else {
            bwe.Z(hseVar4, context, 2131231239, i5);
        }
        c1d c1dVar = this.O;
        if (c1dVar != null) {
            this.J = true;
            this.b.setText(c1dVar.title);
            EditTextBoldCursor editTextBoldCursor7 = this.b;
            editTextBoldCursor7.setSelection(editTextBoldCursor7.length());
            this.a.setText(c1dVar.slug);
            EditTextBoldCursor editTextBoldCursor8 = this.a;
            editTextBoldCursor8.setSelection(editTextBoldCursor8.length());
            this.J = false;
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bf bfVar;
        bf bfVar2;
        int i3 = ws7.N2;
        yue yueVar = this.N;
        zue zueVar = this.M;
        if (i == i3) {
            zue zueVar2 = (zue) objArr[0];
            yue yueVar2 = (yue) objArr[1];
            if (zueVar2 == zueVar && yueVar2 == yueVar && (bfVar2 = this.r) != null) {
                try {
                    bfVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                ave.q(zueVar, true, false);
                finishFragment();
            }
        } else if (i == ws7.O2) {
            zue zueVar3 = (zue) objArr[0];
            yue yueVar3 = (yue) objArr[1];
            if (zueVar3 == zueVar && yueVar3 == yueVar && (bfVar = this.r) != null) {
                try {
                    bfVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
            }
        }
    }

    public final boolean e0(String str, boolean z) {
        mwe mweVar = this.I;
        if (mweVar != null) {
            pm.r(mweVar);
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
                            sk.r0(this, rf6.M0(2131743603, null), rf6.M0(2131745025, null), null);
                            return false;
                        }
                        m0(ave.j7, rf6.M0(2131745025, null));
                        return false;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        if (z) {
                            sk.r0(this, rf6.M0(2131743603, null), rf6.M0(2131745028, null), null);
                            return false;
                        }
                        m0(ave.j7, rf6.M0(2131745028, null));
                        return false;
                    }
                }
            } else {
                m0(ave.j7, rf6.M0(2131745028, null));
                return false;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 64) {
                if (z) {
                    sk.r0(this, rf6.M0(2131743603, null), rf6.M0(2131745027, null), null);
                    return false;
                }
                m0(ave.j7, rf6.M0(2131745027, null));
                return false;
            }
            if (!z) {
                c1d c1dVar = this.O;
                if (str.equals((c1dVar == null || (r11 = c1dVar.slug) == null) ? "" : "")) {
                    m0(ave.q6, rf6.a0("SetUrlAvailable", null, 2131745031, str));
                    return true;
                }
                m0(ave.z6, rf6.M0(2131745030, null));
                this.H = str;
                mwe mweVar2 = new mwe(this, str, (byte) 2);
                this.I = mweVar2;
                pm.i3(mweVar2, 300L);
            }
            return true;
        } else if (z) {
            sk.r0(this, rf6.M0(2131743603, null), rf6.M0(2131745026, null), null);
            return false;
        } else {
            m0(ave.j7, rf6.M0(2131745026, null));
            return false;
        }
    }

    public final void f0(String str) {
        ?? tLMethod = new TLMethod();
        tLMethod.slug = str;
        tLMethod.title = "";
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new boa(this, str, (byte) 18), 2);
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.e6));
        arrayList.add(new dwe(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f6));
        arrayList.add(new dwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Pc));
        arrayList.add(new dwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Qc));
        arrayList.add(new dwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Fd));
        arrayList.add(new dwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Lb));
        arrayList.add(new dwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Hd));
        arrayList.add(new dwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Nb));
        arrayList.add(new dwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Jd));
        arrayList.add(new dwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ob));
        arrayList.add(new dwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ld));
        arrayList.add(new dwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Qb));
        arrayList.add(new dwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Yd));
        arrayList.add(new dwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.dc));
        arrayList.add(new dwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Zd));
        arrayList.add(new dwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Yb));
        return arrayList;
    }

    public final void i0(c1d c1dVar) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            qe4.g(e, true);
        }
        ave.I1(this.M, this.N, c1dVar, this.currentAccount, false);
        finishFragment();
    }

    public final void j0(jxb jxbVar, jzd jzdVar) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            qe4.g(e, true);
        }
        sk.c0(this.currentAccount, jxbVar, this, jzdVar, new Object[0]);
    }

    public final void k0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void l0() {
        if (!e0(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            sk.r0(this, rf6.M0(2131743603, null), rf6.M0(2131743590, null), null);
            return;
        }
        boolean z = this.L;
        c1d c1dVar = this.O;
        if (z) {
            String str = c1dVar.title;
            bf bfVar = new bf(3, null, getParentActivity());
            this.r = bfVar;
            bfVar.setOnCancelListener(new Object());
            this.r.show();
            String obj = this.b.getText().toString();
            c1dVar.title = obj;
            zue zueVar = this.M;
            zueVar.a = obj;
            zueVar.J.slug = this.a.getText().toString();
            ave.w1(zueVar, true, true, true);
            return;
        }
        String str2 = c1dVar.slug;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String str4 = c1dVar.title;
        if (str4 != null) {
            str3 = str4;
        }
        String obj2 = this.a.getText().toString();
        String obj3 = this.b.getText().toString();
        if (str2.equals(obj2) && str3.equals(obj3)) {
            finishFragment();
            return;
        }
        this.r = new bf(3, null, getParentActivity());
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLObject.id = c1dVar.id;
        tLObject.access_hash = c1dVar.access_hash;
        tLMethod.theme = tLObject;
        tLMethod.format = "android";
        tLMethod.slug = obj2;
        tLMethod.title = obj3;
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new boa(this, tLMethod, (byte) 19), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new mu0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void m0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        hse hseVar = this.e;
        boolean z = this.L;
        if (isEmpty) {
            hseVar.setVisibility(8);
            hse hseVar2 = this.d;
            if (z) {
                bwe.Z(hseVar2, getParentActivity(), 2131231238, ave.V6);
                return;
            } else {
                bwe.Z(hseVar2, getParentActivity(), 2131231239, ave.V6);
                return;
            }
        }
        hseVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        hse hseVar3 = this.d;
        if (z) {
            bwe.Z(hseVar3, getParentActivity(), 2131231240, ave.V6);
        } else {
            hseVar3.setBackgroundDrawable(null);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ws7.N2);
        getNotificationCenter().b(this, ws7.O2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ws7.N2);
        getNotificationCenter().n(this, ws7.O2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!gg7.g1().getBoolean("view_animations", true) && this.L) {
            this.a.requestFocus();
            pm.J3(this.a);
        }
        pm.a3(getParentActivity(), this.classGuid);
        pm.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                bwe.l(editTextBoldCursor, 30, ave.A6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                bwe.l(editTextBoldCursor2, 30, ave.A6, null);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !this.L) {
            this.a.requestFocus();
            pm.J3(this.a);
        }
    }
}
