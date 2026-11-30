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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ntb extends e implements ap7 {
    public String E;
    public pbb F;
    public boolean G;
    public SpannableStringBuilder H;
    public final boolean I;
    public final oqb J;
    public final nqb K;
    public final TLRPC.TL_theme L;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public r7 c;
    public xnb d;
    public xnb e;
    public itb f;
    public gpb h;
    public xnb n;
    public hd r;
    public kg5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public ntb(oqb oqbVar, nqb nqbVar, boolean z) {
        super(null);
        TLRPC.TL_theme tL_theme;
        int i;
        this.J = oqbVar;
        this.K = nqbVar;
        if (nqbVar != null) {
            tL_theme = nqbVar.r;
        } else {
            tL_theme = oqbVar.G;
        }
        this.L = tL_theme;
        if (nqbVar != null) {
            i = nqbVar.t;
        } else {
            i = oqbVar.F;
        }
        this.currentAccount = i;
        this.I = z;
    }

    public final boolean X(String str, boolean z) {
        pbb pbbVar = this.F;
        if (pbbVar != null) {
            gl.r(pbbVar);
            this.F = null;
            this.E = null;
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
                            ij.r0(this, sc6.M0(2131743835, null), sc6.M0(2131745222, null), null);
                            return false;
                        }
                        d0(pqb.p7, sc6.M0(2131745222, null));
                        return false;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        if (z) {
                            ij.r0(this, sc6.M0(2131743835, null), sc6.M0(2131745225, null), null);
                            return false;
                        }
                        d0(pqb.p7, sc6.M0(2131745225, null));
                        return false;
                    }
                }
            } else {
                d0(pqb.p7, sc6.M0(2131745225, null));
                return false;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 64) {
                if (z) {
                    ij.r0(this, sc6.M0(2131743835, null), sc6.M0(2131745224, null), null);
                    return false;
                }
                d0(pqb.p7, sc6.M0(2131745224, null));
                return false;
            }
            if (!z) {
                TLRPC.TL_theme tL_theme = this.L;
                if (str.equals((tL_theme == null || (r11 = tL_theme.slug) == null) ? "" : "")) {
                    d0(pqb.w6, sc6.a0("SetUrlAvailable", null, 2131745228, str));
                    return true;
                }
                d0(pqb.F6, sc6.M0(2131745227, null));
                this.E = str;
                pbb pbbVar2 = new pbb(this, str, (byte) 13);
                this.F = pbbVar2;
                gl.e3(pbbVar2, 300L);
            }
            return true;
        } else if (z) {
            ij.r0(this, sc6.M0(2131743835, null), sc6.M0(2131745223, null), null);
            return false;
        } else {
            d0(pqb.p7, sc6.M0(2131745223, null));
            return false;
        }
    }

    public final void Y(String str) {
        TL_account.createTheme createtheme = new TL_account.createTheme();
        createtheme.slug = str;
        createtheme.title = "";
        createtheme.document = new TLRPC.TL_inputDocumentEmpty();
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(createtheme, new tua(this, str, (byte) 14), 2);
    }

    public final void Z(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            yc4.g(e, true);
        }
        pqb.G1(this.J, this.K, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    public final void a0(TLRPC.TL_error tL_error, TL_account.updateTheme updatetheme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            yc4.g(e, true);
        }
        ij.c0(this.currentAccount, tL_error, this, updatetheme, new Object[0]);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.jd));
        hashSet.add(Integer.valueOf(pqb.Db));
        hashSet.add(Integer.valueOf(pqb.Cb));
        hashSet.add(Integer.valueOf(pqb.Bb));
        hashSet.add(Integer.valueOf(pqb.Ab));
        hashSet.add(Integer.valueOf(pqb.tb));
        hashSet.add(Integer.valueOf(pqb.sb));
        hashSet.add(Integer.valueOf(pqb.wb));
        hashSet.add(Integer.valueOf(pqb.vb));
        hashSet.add(Integer.valueOf(pqb.ub));
        hashSet.add(Integer.valueOf(pqb.rb));
        hashSet.add(Integer.valueOf(pqb.ta));
        hashSet.add(Integer.valueOf(pqb.Uc));
        hashSet.add(Integer.valueOf(pqb.ra));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.w6));
        hashSet.add(Integer.valueOf(pqb.F6));
        hashSet.add(Integer.valueOf(pqb.p7));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    public final void b0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void c0() {
        if (!X(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            ij.r0(this, sc6.M0(2131743835, null), sc6.M0(2131743822, null), null);
            return;
        }
        boolean z = this.I;
        TLRPC.TL_theme tL_theme = this.L;
        if (z) {
            String str = tL_theme.title;
            hd hdVar = new hd(3, null, getParentActivity());
            this.r = hdVar;
            hdVar.setOnCancelListener(new Object());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            oqb oqbVar = this.J;
            oqbVar.a = obj;
            oqbVar.G.slug = this.a.getText().toString();
            pqb.v1(oqbVar, true, true, true);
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
        this.r = new hd(3, null, getParentActivity());
        TL_account.updateTheme updatetheme = new TL_account.updateTheme();
        TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
        tL_inputTheme.id = tL_theme.id;
        tL_inputTheme.access_hash = tL_theme.access_hash;
        updatetheme.theme = tL_inputTheme;
        updatetheme.format = "android";
        updatetheme.slug = obj2;
        int i = updatetheme.flags;
        updatetheme.title = obj3;
        updatetheme.flags = i | 3;
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatetheme, new tua(this, updatetheme, (byte) 15), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new gt0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.I;
        if (z) {
            aVar.setTitle(sc6.M0(2131747998, null));
        } else {
            aVar.setTitle(sc6.M0(2131751175, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 20));
        this.c = this.actionBar.u().e(1, sc6.M0(2131751311, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        nrb.h(pqb.a7, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new e02((byte) 29));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i2 = pqb.d6;
        nrb.h(i2, null, linearLayout4);
        linearLayout2.addView(this.x, que.o(-1, -2));
        kg5 kg5Var = new kg5(context, 23);
        this.s = kg5Var;
        kg5Var.setText(sc6.M0(2131748943, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i3 = pqb.H6;
        nrb.D(editTextBoldCursor2, i3, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i4 = pqb.G6;
        nrb.X(editTextBoldCursor3, i4, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        EditTextBoldCursor editTextBoldCursor4 = this.b;
        if (sc6.a0) {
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
        this.b.setHint(sc6.M0(2131743821, null));
        nrb.v(this.b, i4, null);
        this.b.setCursorSize(gl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, que.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final ntb b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                r7 r7Var;
                byte b = r2;
                ntb ntbVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        gl.u1(ntbVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (r7Var = ntbVar.c) == null) {
                            return false;
                        }
                        r7Var.performClick();
                        return true;
                }
            }
        });
        this.x.addView(new g6c(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, que.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor5;
        editTextBoldCursor5.setText(getMessagesController().N2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        nrb.D(this.w, i3, null);
        nrb.X(this.w, i4, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, que.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor6;
        editTextBoldCursor6.setTextSize(1, 18.0f);
        nrb.D(this.a, i3, null);
        nrb.X(this.a, i4, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(sc6.M0(2131745221, null));
        nrb.v(this.a, i4, null);
        this.a.setCursorSize(gl.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, que.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final ntb b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                r7 r7Var;
                byte b = r2;
                ntb ntbVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        gl.u1(ntbVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (r7Var = ntbVar.c) == null) {
                            return false;
                        }
                        r7Var.performClick();
                        return true;
                }
            }
        });
        this.a.addTextChangedListener(new si6(this, (byte) 18));
        if (z) {
            this.a.setOnFocusChangeListener(new ts0(this, (byte) 19));
        }
        xnb xnbVar = new xnb(context);
        this.e = xnbVar;
        int i5 = pqb.b7;
        nrb.Z(xnbVar, context, 2131231236, i5);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, que.o(-1, -2));
        xnb xnbVar2 = new xnb(context);
        this.d = xnbVar2;
        xnbVar2.getTextView().setMovementMethod(new cl((byte) 3));
        nrb.C(this.d.getTextView(), pqb.K6, null);
        xnb xnbVar3 = this.d;
        if (z) {
            xnbVar3.setText(gl.T2(sc6.M0(2131743830, null)));
        } else {
            SpannableStringBuilder T2 = gl.T2(sc6.M0(2131743789, null));
            this.H = T2;
            xnbVar3.setText(T2);
        }
        linearLayout2.addView(this.d, que.o(-1, -2));
        xnb xnbVar4 = this.d;
        if (z) {
            nrb.Z(xnbVar4, context, 2131231235, i5);
            itb itbVar = new itb(context, this.parentLayout, 1);
            this.f = itbVar;
            linearLayout2.addView(itbVar, que.o(-1, -2));
            gpb gpbVar = new gpb(context);
            this.h = gpbVar;
            hf0 L0 = pqb.L0(true);
            jrb M = nrb.M(i2);
            jrb M2 = nrb.M(pqb.i6);
            gpbVar.setBackground(L0);
            nrb.j(gpbVar, L0, M, M2, null);
            this.h.b(sc6.M0(2131743446, null), false);
            linearLayout2.addView(this.h, que.o(-1, -2));
            this.h.setOnClickListener(new slb(this, context, (byte) 2));
            xnb xnbVar5 = new xnb(context);
            this.n = xnbVar5;
            xnbVar5.setText(gl.T2(sc6.M0(2131743445, null)));
            nrb.Z(this.n, context, 2131231236, i5);
            linearLayout2.addView(this.n, que.o(-1, -2));
        } else {
            nrb.Z(xnbVar4, context, 2131231236, i5);
        }
        TLRPC.TL_theme tL_theme = this.L;
        if (tL_theme != null) {
            this.G = true;
            this.b.setText(tL_theme.title);
            EditTextBoldCursor editTextBoldCursor7 = this.b;
            editTextBoldCursor7.setSelection(editTextBoldCursor7.length());
            this.a.setText(tL_theme.slug);
            EditTextBoldCursor editTextBoldCursor8 = this.a;
            editTextBoldCursor8.setSelection(editTextBoldCursor8.length());
            this.G = false;
        }
        return this.fragmentView;
    }

    public final void d0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        xnb xnbVar = this.e;
        boolean z = this.I;
        if (isEmpty) {
            xnbVar.setVisibility(8);
            xnb xnbVar2 = this.d;
            if (z) {
                nrb.Z(xnbVar2, getParentActivity(), 2131231235, pqb.b7);
                return;
            } else {
                nrb.Z(xnbVar2, getParentActivity(), 2131231236, pqb.b7);
                return;
            }
        }
        xnbVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        xnb xnbVar3 = this.d;
        if (z) {
            nrb.Z(xnbVar3, getParentActivity(), 2131231237, pqb.b7);
        } else {
            xnbVar3.setBackgroundDrawable(null);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hd hdVar;
        hd hdVar2;
        int i3 = ep7.M2;
        nqb nqbVar = this.K;
        oqb oqbVar = this.J;
        if (i == i3) {
            oqb oqbVar2 = (oqb) objArr[0];
            nqb nqbVar2 = (nqb) objArr[1];
            if (oqbVar2 == oqbVar && nqbVar2 == nqbVar && (hdVar2 = this.r) != null) {
                try {
                    hdVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                pqb.t(oqbVar, true, false);
                finishFragment();
            }
        } else if (i == ep7.N2) {
            oqb oqbVar3 = (oqb) objArr[0];
            nqb nqbVar3 = (nqb) objArr[1];
            if (oqbVar3 == oqbVar && nqbVar3 == nqbVar && (hdVar = this.r) != null) {
                try {
                    hdVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                }
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.k6));
        arrayList.add(new prb(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.l6));
        arrayList.add(new prb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Vc));
        arrayList.add(new prb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Wc));
        arrayList.add(new prb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ld));
        arrayList.add(new prb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Rb));
        arrayList.add(new prb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Nd));
        arrayList.add(new prb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Tb));
        arrayList.add(new prb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Pd));
        arrayList.add(new prb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ub));
        arrayList.add(new prb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Rd));
        arrayList.add(new prb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Wb));
        arrayList.add(new prb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.ee));
        arrayList.add(new prb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.jc));
        arrayList.add(new prb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.fe));
        arrayList.add(new prb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.ec));
        return arrayList;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ep7.M2);
        getNotificationCenter().b(this, ep7.N2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ep7.M2);
        getNotificationCenter().n(this, ep7.N2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!ce7.e1().getBoolean("view_animations", true) && this.I) {
            this.a.requestFocus();
            gl.F3(this.a);
        }
        gl.W2(getParentActivity(), this.classGuid);
        gl.z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                nrb.l(editTextBoldCursor, 30, pqb.G6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                nrb.l(editTextBoldCursor2, 30, pqb.G6, null);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !this.I) {
            this.a.requestFocus();
            gl.F3(this.a);
        }
    }
}
