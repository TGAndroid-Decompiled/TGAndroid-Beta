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
public final class uwb extends e implements as7 {
    public String E;
    public ieb F;
    public boolean G;
    public SpannableStringBuilder H;
    public final boolean I;
    public final vtb J;
    public final utb K;
    public final TLRPC.TL_theme L;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public r7 c;
    public grb d;
    public grb e;
    public pwb f;
    public osb h;
    public grb n;
    public qd r;
    public hj5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public uwb(vtb vtbVar, utb utbVar, boolean z) {
        super(null);
        TLRPC.TL_theme tL_theme;
        int i;
        this.J = vtbVar;
        this.K = utbVar;
        if (utbVar != null) {
            tL_theme = utbVar.r;
        } else {
            tL_theme = vtbVar.G;
        }
        this.L = tL_theme;
        if (utbVar != null) {
            i = utbVar.t;
        } else {
            i = vtbVar.F;
        }
        this.currentAccount = i;
        this.I = z;
    }

    public final boolean Z(String str, boolean z) {
        ieb iebVar = this.F;
        if (iebVar != null) {
            pl.r(iebVar);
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
                            rj.r0(this, qf6.M0(2131743827, null), qf6.M0(2131745215, null), null);
                            return false;
                        }
                        f0(wtb.p7, qf6.M0(2131745215, null));
                        return false;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        if (z) {
                            rj.r0(this, qf6.M0(2131743827, null), qf6.M0(2131745218, null), null);
                            return false;
                        }
                        f0(wtb.p7, qf6.M0(2131745218, null));
                        return false;
                    }
                }
            } else {
                f0(wtb.p7, qf6.M0(2131745218, null));
                return false;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 64) {
                if (z) {
                    rj.r0(this, qf6.M0(2131743827, null), qf6.M0(2131745217, null), null);
                    return false;
                }
                f0(wtb.p7, qf6.M0(2131745217, null));
                return false;
            }
            if (!z) {
                TLRPC.TL_theme tL_theme = this.L;
                if (str.equals((tL_theme == null || (r11 = tL_theme.slug) == null) ? "" : "")) {
                    f0(wtb.w6, qf6.a0("SetUrlAvailable", null, 2131745221, str));
                    return true;
                }
                f0(wtb.F6, qf6.M0(2131745220, null));
                this.E = str;
                ieb iebVar2 = new ieb(this, str, (byte) 15);
                this.F = iebVar2;
                pl.f3(iebVar2, 300L);
            }
            return true;
        } else if (z) {
            rj.r0(this, qf6.M0(2131743827, null), qf6.M0(2131745216, null), null);
            return false;
        } else {
            f0(wtb.p7, qf6.M0(2131745216, null));
            return false;
        }
    }

    public final void a0(String str) {
        TL_account.createTheme createtheme = new TL_account.createTheme();
        createtheme.slug = str;
        createtheme.title = "";
        createtheme.document = new TLRPC.TL_inputDocumentEmpty();
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(createtheme, new zxa(this, str, (byte) 14), 2);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.jd));
        hashSet.add(Integer.valueOf(wtb.Db));
        hashSet.add(Integer.valueOf(wtb.Cb));
        hashSet.add(Integer.valueOf(wtb.Bb));
        hashSet.add(Integer.valueOf(wtb.Ab));
        hashSet.add(Integer.valueOf(wtb.tb));
        hashSet.add(Integer.valueOf(wtb.sb));
        hashSet.add(Integer.valueOf(wtb.wb));
        hashSet.add(Integer.valueOf(wtb.vb));
        hashSet.add(Integer.valueOf(wtb.ub));
        hashSet.add(Integer.valueOf(wtb.rb));
        hashSet.add(Integer.valueOf(wtb.ta));
        hashSet.add(Integer.valueOf(wtb.Uc));
        hashSet.add(Integer.valueOf(wtb.ra));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.w6));
        hashSet.add(Integer.valueOf(wtb.F6));
        hashSet.add(Integer.valueOf(wtb.p7));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    public final void b0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            ve4.g(e, true);
        }
        wtb.G1(this.J, this.K, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    public final void c0(TLRPC.TL_error tL_error, TL_account.updateTheme updatetheme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            ve4.g(e, true);
        }
        rj.c0(this.currentAccount, tL_error, this, updatetheme, new Object[0]);
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.I;
        if (z) {
            aVar.setTitle(qf6.M0(2131747995, null));
        } else {
            aVar.setTitle(qf6.M0(2131751175, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 19));
        this.c = this.actionBar.w().e(1, qf6.M0(2131751311, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        uub.h(wtb.a7, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new e12((byte) 29));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i2 = wtb.d6;
        uub.h(i2, null, linearLayout4);
        linearLayout2.addView(this.x, sye.o(-1, -2));
        hj5 hj5Var = new hj5(context, 23);
        this.s = hj5Var;
        hj5Var.setText(qf6.M0(2131748943, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i3 = wtb.H6;
        uub.D(editTextBoldCursor2, i3, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i4 = wtb.G6;
        uub.X(editTextBoldCursor3, i4, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        EditTextBoldCursor editTextBoldCursor4 = this.b;
        if (qf6.a0) {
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
        this.b.setHint(qf6.M0(2131743813, null));
        uub.v(this.b, i4, null);
        this.b.setCursorSize(pl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, sye.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final uwb b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                r7 r7Var;
                byte b = r2;
                uwb uwbVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        pl.v1(uwbVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (r7Var = uwbVar.c) == null) {
                            return false;
                        }
                        r7Var.performClick();
                        return true;
                }
            }
        });
        this.x.addView(new n9c(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, sye.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor5;
        editTextBoldCursor5.setText(getMessagesController().P2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        uub.D(this.w, i3, null);
        uub.X(this.w, i4, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, sye.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor6;
        editTextBoldCursor6.setTextSize(1, 18.0f);
        uub.D(this.a, i3, null);
        uub.X(this.a, i4, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(qf6.M0(2131745214, null));
        uub.v(this.a, i4, null);
        this.a.setCursorSize(pl.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, sye.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final uwb b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                r7 r7Var;
                byte b = r2;
                uwb uwbVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        pl.v1(uwbVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (r7Var = uwbVar.c) == null) {
                            return false;
                        }
                        r7Var.performClick();
                        return true;
                }
            }
        });
        this.a.addTextChangedListener(new ql6(this, (byte) 18));
        if (z) {
            this.a.setOnFocusChangeListener(new st0(this, (byte) 19));
        }
        grb grbVar = new grb(context);
        this.e = grbVar;
        int i5 = wtb.b7;
        uub.Z(grbVar, context, 2131231236, i5);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, sye.o(-1, -2));
        grb grbVar2 = new grb(context);
        this.d = grbVar2;
        grbVar2.getTextView().setMovementMethod(new ll((byte) 3));
        uub.C(this.d.getTextView(), wtb.K6, null);
        grb grbVar3 = this.d;
        if (z) {
            grbVar3.setText(pl.U2(qf6.M0(2131743822, null)));
        } else {
            SpannableStringBuilder U2 = pl.U2(qf6.M0(2131743781, null));
            this.H = U2;
            grbVar3.setText(U2);
        }
        linearLayout2.addView(this.d, sye.o(-1, -2));
        grb grbVar4 = this.d;
        if (z) {
            uub.Z(grbVar4, context, 2131231235, i5);
            pwb pwbVar = new pwb(context, this.parentLayout, 1);
            this.f = pwbVar;
            linearLayout2.addView(pwbVar, sye.o(-1, -2));
            osb osbVar = new osb(context);
            this.h = osbVar;
            fg0 L0 = wtb.L0(true);
            qub M = uub.M(i2);
            qub M2 = uub.M(wtb.i6);
            osbVar.setBackground(L0);
            uub.j(osbVar, L0, M, M2, null);
            this.h.b(qf6.M0(2131743438, null), false);
            linearLayout2.addView(this.h, sye.o(-1, -2));
            this.h.setOnClickListener(new aob(this, context, (byte) 3));
            grb grbVar5 = new grb(context);
            this.n = grbVar5;
            grbVar5.setText(pl.U2(qf6.M0(2131743437, null)));
            uub.Z(this.n, context, 2131231236, i5);
            linearLayout2.addView(this.n, sye.o(-1, -2));
        } else {
            uub.Z(grbVar4, context, 2131231236, i5);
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

    public final void d0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qd qdVar;
        qd qdVar2;
        int i3 = es7.L2;
        utb utbVar = this.K;
        vtb vtbVar = this.J;
        if (i == i3) {
            vtb vtbVar2 = (vtb) objArr[0];
            utb utbVar2 = (utb) objArr[1];
            if (vtbVar2 == vtbVar && utbVar2 == utbVar && (qdVar2 = this.r) != null) {
                try {
                    qdVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                wtb.t(vtbVar, true, false);
                finishFragment();
            }
        } else if (i == es7.M2) {
            vtb vtbVar3 = (vtb) objArr[0];
            utb utbVar3 = (utb) objArr[1];
            if (vtbVar3 == vtbVar && utbVar3 == utbVar && (qdVar = this.r) != null) {
                try {
                    qdVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
            }
        }
    }

    public final void e0() {
        if (!Z(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            rj.r0(this, qf6.M0(2131743827, null), qf6.M0(2131743814, null), null);
            return;
        }
        boolean z = this.I;
        TLRPC.TL_theme tL_theme = this.L;
        if (z) {
            String str = tL_theme.title;
            qd qdVar = new qd(3, null, getParentActivity());
            this.r = qdVar;
            qdVar.setOnCancelListener(new Object());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            vtb vtbVar = this.J;
            vtbVar.a = obj;
            vtbVar.G.slug = this.a.getText().toString();
            wtb.v1(vtbVar, true, true, true);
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
        this.r = new qd(3, null, getParentActivity());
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
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatetheme, new zxa(this, updatetheme, (byte) 15), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new fu0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void f0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        grb grbVar = this.e;
        boolean z = this.I;
        if (isEmpty) {
            grbVar.setVisibility(8);
            grb grbVar2 = this.d;
            if (z) {
                uub.Z(grbVar2, getParentActivity(), 2131231235, wtb.b7);
                return;
            } else {
                uub.Z(grbVar2, getParentActivity(), 2131231236, wtb.b7);
                return;
            }
        }
        grbVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        grb grbVar3 = this.d;
        if (z) {
            uub.Z(grbVar3, getParentActivity(), 2131231237, wtb.b7);
        } else {
            grbVar3.setBackgroundDrawable(null);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.k6));
        arrayList.add(new wub(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l6));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Vc));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Wc));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ld));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Rb));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Nd));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Tb));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Pd));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ub));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Rd));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Wb));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.ee));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.jc));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.fe));
        arrayList.add(new wub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.ec));
        return arrayList;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, es7.L2);
        getNotificationCenter().b(this, es7.M2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, es7.L2);
        getNotificationCenter().n(this, es7.M2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!ah7.e1().getBoolean("view_animations", true) && this.I) {
            this.a.requestFocus();
            pl.G3(this.a);
        }
        pl.X2(getParentActivity(), this.classGuid);
        pl.A2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                uub.l(editTextBoldCursor, 30, wtb.G6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                uub.l(editTextBoldCursor2, 30, wtb.G6, null);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !this.I) {
            this.a.requestFocus();
            pl.G3(this.a);
        }
    }
}
