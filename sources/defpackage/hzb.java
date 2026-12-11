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
public final class hzb extends e implements nu7 {
    public String E;
    public nqb F;
    public boolean G;
    public SpannableStringBuilder H;
    public final boolean I;
    public final iwb J;
    public final hwb K;
    public final TLRPC.TL_theme L;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public t7 c;
    public rtb d;
    public rtb e;
    public czb f;
    public avb h;
    public rtb n;
    public ce r;
    public yk5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public hzb(iwb iwbVar, hwb hwbVar, boolean z) {
        super(null);
        TLRPC.TL_theme tL_theme;
        int i;
        this.J = iwbVar;
        this.K = hwbVar;
        if (hwbVar != null) {
            tL_theme = hwbVar.r;
        } else {
            tL_theme = iwbVar.G;
        }
        this.L = tL_theme;
        if (hwbVar != null) {
            i = hwbVar.t;
        } else {
            i = iwbVar.F;
        }
        this.currentAccount = i;
        this.I = z;
    }

    public final boolean a0(String str, boolean z) {
        nqb nqbVar = this.F;
        if (nqbVar != null) {
            am.r(nqbVar);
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
                            ck.r0(this, jh6.M0(2131743762, null), jh6.M0(2131745152, null), null);
                            return false;
                        }
                        g0(jwb.p7, jh6.M0(2131745152, null));
                        return false;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        if (z) {
                            ck.r0(this, jh6.M0(2131743762, null), jh6.M0(2131745155, null), null);
                            return false;
                        }
                        g0(jwb.p7, jh6.M0(2131745155, null));
                        return false;
                    }
                }
            } else {
                g0(jwb.p7, jh6.M0(2131745155, null));
                return false;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 64) {
                if (z) {
                    ck.r0(this, jh6.M0(2131743762, null), jh6.M0(2131745154, null), null);
                    return false;
                }
                g0(jwb.p7, jh6.M0(2131745154, null));
                return false;
            }
            if (!z) {
                TLRPC.TL_theme tL_theme = this.L;
                if (str.equals((tL_theme == null || (r11 = tL_theme.slug) == null) ? "" : "")) {
                    g0(jwb.w6, jh6.a0("SetUrlAvailable", null, 2131745158, str));
                    return true;
                }
                g0(jwb.F6, jh6.M0(2131745157, null));
                this.E = str;
                nqb nqbVar2 = new nqb(this, str, (byte) 6);
                this.F = nqbVar2;
                am.g3(nqbVar2, 300L);
            }
            return true;
        } else if (z) {
            ck.r0(this, jh6.M0(2131743762, null), jh6.M0(2131745153, null), null);
            return false;
        } else {
            g0(jwb.p7, jh6.M0(2131745153, null));
            return false;
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.jd));
        hashSet.add(Integer.valueOf(jwb.Db));
        hashSet.add(Integer.valueOf(jwb.Cb));
        hashSet.add(Integer.valueOf(jwb.Bb));
        hashSet.add(Integer.valueOf(jwb.Ab));
        hashSet.add(Integer.valueOf(jwb.tb));
        hashSet.add(Integer.valueOf(jwb.sb));
        hashSet.add(Integer.valueOf(jwb.wb));
        hashSet.add(Integer.valueOf(jwb.vb));
        hashSet.add(Integer.valueOf(jwb.ub));
        hashSet.add(Integer.valueOf(jwb.rb));
        hashSet.add(Integer.valueOf(jwb.ta));
        hashSet.add(Integer.valueOf(jwb.Uc));
        hashSet.add(Integer.valueOf(jwb.ra));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.w6));
        hashSet.add(Integer.valueOf(jwb.F6));
        hashSet.add(Integer.valueOf(jwb.p7));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    public final void b0(String str) {
        TL_account.createTheme createtheme = new TL_account.createTheme();
        createtheme.slug = str;
        createtheme.title = "";
        createtheme.document = new TLRPC.TL_inputDocumentEmpty();
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(createtheme, new g1b(this, str, (byte) 13), 2);
    }

    public final void c0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            lf4.g(e, true);
        }
        jwb.I1(this.J, this.K, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.I;
        if (z) {
            aVar.setTitle(jh6.M0(2131747979, null));
        } else {
            aVar.setTitle(jh6.M0(2131751177, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new mv8(this, (byte) 19));
        this.c = this.actionBar.x().d(1, jh6.M0(2131751313, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        hxb.h(jwb.a7, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new y52((byte) 25));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i2 = jwb.d6;
        hxb.h(i2, null, linearLayout4);
        linearLayout2.addView(this.x, b1f.o(-1, -2));
        yk5 yk5Var = new yk5(context, 23);
        this.s = yk5Var;
        yk5Var.setText(jh6.M0(2131748927, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i3 = jwb.H6;
        hxb.D(editTextBoldCursor2, i3, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i4 = jwb.G6;
        hxb.X(editTextBoldCursor3, i4, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        EditTextBoldCursor editTextBoldCursor4 = this.b;
        if (jh6.a0) {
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
        this.b.setHint(jh6.M0(2131743748, null));
        hxb.v(this.b, i4, null);
        this.b.setCursorSize(am.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, b1f.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final hzb b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                hzb hzbVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        am.w1(hzbVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = hzbVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.x.addView(new vbc(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, b1f.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor5;
        editTextBoldCursor5.setText(getMessagesController().P2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        hxb.D(this.w, i3, null);
        hxb.X(this.w, i4, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, b1f.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor6;
        editTextBoldCursor6.setTextSize(1, 18.0f);
        hxb.D(this.a, i3, null);
        hxb.X(this.a, i4, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(jh6.M0(2131745151, null));
        hxb.v(this.a, i4, null);
        this.a.setCursorSize(am.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, b1f.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final hzb b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                hzb hzbVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        am.w1(hzbVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = hzbVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.a.addTextChangedListener(new rl6(this, (byte) 20));
        if (z) {
            this.a.setOnFocusChangeListener(new cu0(this, (byte) 19));
        }
        rtb rtbVar = new rtb(context);
        this.e = rtbVar;
        int i5 = jwb.b7;
        hxb.Z(rtbVar, context, 2131231236, i5);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, b1f.o(-1, -2));
        rtb rtbVar2 = new rtb(context);
        this.d = rtbVar2;
        rtbVar2.getTextView().setMovementMethod(new wl((byte) 3));
        hxb.C(this.d.getTextView(), jwb.K6, null);
        rtb rtbVar3 = this.d;
        if (z) {
            rtbVar3.setText(am.V2(jh6.M0(2131743757, null)));
        } else {
            SpannableStringBuilder V2 = am.V2(jh6.M0(2131743716, null));
            this.H = V2;
            rtbVar3.setText(V2);
        }
        linearLayout2.addView(this.d, b1f.o(-1, -2));
        rtb rtbVar4 = this.d;
        if (z) {
            hxb.Z(rtbVar4, context, 2131231235, i5);
            czb czbVar = new czb(context, this.parentLayout, 1);
            this.f = czbVar;
            linearLayout2.addView(czbVar, b1f.o(-1, -2));
            avb avbVar = new avb(context);
            this.h = avbVar;
            pg0 M0 = jwb.M0(true);
            dxb M = hxb.M(i2);
            dxb M2 = hxb.M(jwb.i6);
            avbVar.setBackground(M0);
            hxb.j(avbVar, M0, M, M2, null);
            this.h.b(jh6.M0(2131743373, null), false);
            linearLayout2.addView(this.h, b1f.o(-1, -2));
            this.h.setOnClickListener(new tib(this, context, (byte) 5));
            rtb rtbVar5 = new rtb(context);
            this.n = rtbVar5;
            rtbVar5.setText(am.V2(jh6.M0(2131743372, null)));
            hxb.Z(this.n, context, 2131231236, i5);
            linearLayout2.addView(this.n, b1f.o(-1, -2));
        } else {
            hxb.Z(rtbVar4, context, 2131231236, i5);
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

    public final void d0(TLRPC.TL_error tL_error, TL_account.updateTheme updatetheme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            lf4.g(e, true);
        }
        ck.c0(this.currentAccount, tL_error, this, updatetheme, new Object[0]);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ce ceVar;
        ce ceVar2;
        int i3 = ru7.N2;
        hwb hwbVar = this.K;
        iwb iwbVar = this.J;
        if (i == i3) {
            iwb iwbVar2 = (iwb) objArr[0];
            hwb hwbVar2 = (hwb) objArr[1];
            if (iwbVar2 == iwbVar && hwbVar2 == hwbVar && (ceVar2 = this.r) != null) {
                try {
                    ceVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                jwb.t(iwbVar, true, false);
                finishFragment();
            }
        } else if (i == ru7.O2) {
            iwb iwbVar3 = (iwb) objArr[0];
            hwb hwbVar3 = (hwb) objArr[1];
            if (iwbVar3 == iwbVar && hwbVar3 == hwbVar && (ceVar = this.r) != null) {
                try {
                    ceVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                }
            }
        }
    }

    public final void e0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void f0() {
        if (!a0(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            ck.r0(this, jh6.M0(2131743762, null), jh6.M0(2131743749, null), null);
            return;
        }
        boolean z = this.I;
        TLRPC.TL_theme tL_theme = this.L;
        if (z) {
            String str = tL_theme.title;
            ce ceVar = new ce(3, null, getParentActivity());
            this.r = ceVar;
            ceVar.setOnCancelListener(new Object());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            iwb iwbVar = this.J;
            iwbVar.a = obj;
            iwbVar.G.slug = this.a.getText().toString();
            jwb.x1(iwbVar, true, true, true);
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
        this.r = new ce(3, null, getParentActivity());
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
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatetheme, new g1b(this, updatetheme, (byte) 14), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new pu0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void g0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        rtb rtbVar = this.e;
        boolean z = this.I;
        if (isEmpty) {
            rtbVar.setVisibility(8);
            rtb rtbVar2 = this.d;
            if (z) {
                hxb.Z(rtbVar2, getParentActivity(), 2131231235, jwb.b7);
                return;
            } else {
                hxb.Z(rtbVar2, getParentActivity(), 2131231236, jwb.b7);
                return;
            }
        }
        rtbVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        rtb rtbVar3 = this.d;
        if (z) {
            hxb.Z(rtbVar3, getParentActivity(), 2131231237, jwb.b7);
        } else {
            rtbVar3.setBackgroundDrawable(null);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.k6));
        arrayList.add(new jxb(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.l6));
        arrayList.add(new jxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Vc));
        arrayList.add(new jxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Wc));
        arrayList.add(new jxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Ld));
        arrayList.add(new jxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Rb));
        arrayList.add(new jxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Nd));
        arrayList.add(new jxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Tb));
        arrayList.add(new jxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Pd));
        arrayList.add(new jxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Ub));
        arrayList.add(new jxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Rd));
        arrayList.add(new jxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Wb));
        arrayList.add(new jxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ee));
        arrayList.add(new jxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.jc));
        arrayList.add(new jxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.fe));
        arrayList.add(new jxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ec));
        return arrayList;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ru7.N2);
        getNotificationCenter().b(this, ru7.O2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ru7.N2);
        getNotificationCenter().n(this, ru7.O2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!li7.e1().getBoolean("view_animations", true) && this.I) {
            this.a.requestFocus();
            am.H3(this.a);
        }
        am.Y2(getParentActivity(), this.classGuid);
        am.B2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                hxb.l(editTextBoldCursor, 30, jwb.G6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                hxb.l(editTextBoldCursor2, 30, jwb.G6, null);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !this.I) {
            this.a.requestFocus();
            am.H3(this.a);
        }
    }
}
