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
public final class cwb extends e implements kr7 {
    public String E;
    public pdb F;
    public boolean G;
    public SpannableStringBuilder H;
    public final boolean I;
    public final dtb J;
    public final ctb K;
    public final TLRPC.TL_theme L;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public r7 c;
    public nqb d;
    public nqb e;
    public xvb f;
    public vrb h;
    public nqb n;
    public hd r;
    public li5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public cwb(dtb dtbVar, ctb ctbVar, boolean z) {
        super(null);
        TLRPC.TL_theme tL_theme;
        int i;
        this.J = dtbVar;
        this.K = ctbVar;
        if (ctbVar != null) {
            tL_theme = ctbVar.r;
        } else {
            tL_theme = dtbVar.G;
        }
        this.L = tL_theme;
        if (ctbVar != null) {
            i = ctbVar.t;
        } else {
            i = dtbVar.F;
        }
        this.currentAccount = i;
        this.I = z;
    }

    public final boolean Z(String str, boolean z) {
        pdb pdbVar = this.F;
        if (pdbVar != null) {
            gl.r(pdbVar);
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
                            ij.r0(this, ue6.M0(2131743833, null), ue6.M0(2131745220, null), null);
                            return false;
                        }
                        f0(etb.p7, ue6.M0(2131745220, null));
                        return false;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        if (z) {
                            ij.r0(this, ue6.M0(2131743833, null), ue6.M0(2131745223, null), null);
                            return false;
                        }
                        f0(etb.p7, ue6.M0(2131745223, null));
                        return false;
                    }
                }
            } else {
                f0(etb.p7, ue6.M0(2131745223, null));
                return false;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 64) {
                if (z) {
                    ij.r0(this, ue6.M0(2131743833, null), ue6.M0(2131745222, null), null);
                    return false;
                }
                f0(etb.p7, ue6.M0(2131745222, null));
                return false;
            }
            if (!z) {
                TLRPC.TL_theme tL_theme = this.L;
                if (str.equals((tL_theme == null || (r11 = tL_theme.slug) == null) ? "" : "")) {
                    f0(etb.w6, ue6.a0("SetUrlAvailable", null, 2131745226, str));
                    return true;
                }
                f0(etb.F6, ue6.M0(2131745225, null));
                this.E = str;
                pdb pdbVar2 = new pdb(this, str, (byte) 15);
                this.F = pdbVar2;
                gl.e3(pdbVar2, 300L);
            }
            return true;
        } else if (z) {
            ij.r0(this, ue6.M0(2131743833, null), ue6.M0(2131745221, null), null);
            return false;
        } else {
            f0(etb.p7, ue6.M0(2131745221, null));
            return false;
        }
    }

    public final void a0(String str) {
        TL_account.createTheme createtheme = new TL_account.createTheme();
        createtheme.slug = str;
        createtheme.title = "";
        createtheme.document = new TLRPC.TL_inputDocumentEmpty();
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(createtheme, new gxa(this, str, (byte) 14), 2);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.jd));
        hashSet.add(Integer.valueOf(etb.Db));
        hashSet.add(Integer.valueOf(etb.Cb));
        hashSet.add(Integer.valueOf(etb.Bb));
        hashSet.add(Integer.valueOf(etb.Ab));
        hashSet.add(Integer.valueOf(etb.tb));
        hashSet.add(Integer.valueOf(etb.sb));
        hashSet.add(Integer.valueOf(etb.wb));
        hashSet.add(Integer.valueOf(etb.vb));
        hashSet.add(Integer.valueOf(etb.ub));
        hashSet.add(Integer.valueOf(etb.rb));
        hashSet.add(Integer.valueOf(etb.ta));
        hashSet.add(Integer.valueOf(etb.Uc));
        hashSet.add(Integer.valueOf(etb.ra));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.w6));
        hashSet.add(Integer.valueOf(etb.F6));
        hashSet.add(Integer.valueOf(etb.p7));
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
    }

    public final void b0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            zd4.g(e, true);
        }
        etb.G1(this.J, this.K, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    public final void c0(TLRPC.TL_error tL_error, TL_account.updateTheme updatetheme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            zd4.g(e, true);
        }
        ij.c0(this.currentAccount, tL_error, this, updatetheme, new Object[0]);
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.I;
        if (z) {
            aVar.setTitle(ue6.M0(2131747998, null));
        } else {
            aVar.setTitle(ue6.M0(2131751175, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 19));
        this.c = this.actionBar.x().e(1, ue6.M0(2131751311, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        cub.h(etb.a7, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new q02((byte) 29));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i2 = etb.d6;
        cub.h(i2, null, linearLayout4);
        linearLayout2.addView(this.x, vxe.o(-1, -2));
        li5 li5Var = new li5(context, 23);
        this.s = li5Var;
        li5Var.setText(ue6.M0(2131748943, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i3 = etb.H6;
        cub.D(editTextBoldCursor2, i3, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i4 = etb.G6;
        cub.X(editTextBoldCursor3, i4, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        EditTextBoldCursor editTextBoldCursor4 = this.b;
        if (ue6.a0) {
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
        this.b.setHint(ue6.M0(2131743819, null));
        cub.v(this.b, i4, null);
        this.b.setCursorSize(gl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, vxe.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final cwb b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                r7 r7Var;
                byte b = r2;
                cwb cwbVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        gl.u1(cwbVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (r7Var = cwbVar.c) == null) {
                            return false;
                        }
                        r7Var.performClick();
                        return true;
                }
            }
        });
        this.x.addView(new u8c(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, vxe.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor5;
        editTextBoldCursor5.setText(getMessagesController().N2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        cub.D(this.w, i3, null);
        cub.X(this.w, i4, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, vxe.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor6;
        editTextBoldCursor6.setTextSize(1, 18.0f);
        cub.D(this.a, i3, null);
        cub.X(this.a, i4, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(ue6.M0(2131745219, null));
        cub.v(this.a, i4, null);
        this.a.setCursorSize(gl.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, vxe.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final cwb b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                r7 r7Var;
                byte b = r2;
                cwb cwbVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        gl.u1(cwbVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (r7Var = cwbVar.c) == null) {
                            return false;
                        }
                        r7Var.performClick();
                        return true;
                }
            }
        });
        this.a.addTextChangedListener(new uk6(this, (byte) 18));
        if (z) {
            this.a.setOnFocusChangeListener(new ft0(this, (byte) 19));
        }
        nqb nqbVar = new nqb(context);
        this.e = nqbVar;
        int i5 = etb.b7;
        cub.Z(nqbVar, context, 2131231236, i5);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, vxe.o(-1, -2));
        nqb nqbVar2 = new nqb(context);
        this.d = nqbVar2;
        nqbVar2.getTextView().setMovementMethod(new cl((byte) 3));
        cub.C(this.d.getTextView(), etb.K6, null);
        nqb nqbVar3 = this.d;
        if (z) {
            nqbVar3.setText(gl.T2(ue6.M0(2131743828, null)));
        } else {
            SpannableStringBuilder T2 = gl.T2(ue6.M0(2131743787, null));
            this.H = T2;
            nqbVar3.setText(T2);
        }
        linearLayout2.addView(this.d, vxe.o(-1, -2));
        nqb nqbVar4 = this.d;
        if (z) {
            cub.Z(nqbVar4, context, 2131231235, i5);
            xvb xvbVar = new xvb(context, this.parentLayout, 1);
            this.f = xvbVar;
            linearLayout2.addView(xvbVar, vxe.o(-1, -2));
            vrb vrbVar = new vrb(context);
            this.h = vrbVar;
            rf0 L0 = etb.L0(true);
            ytb M = cub.M(i2);
            ytb M2 = cub.M(etb.i6);
            vrbVar.setBackground(L0);
            cub.j(vrbVar, L0, M, M2, null);
            this.h.b(ue6.M0(2131743444, null), false);
            linearLayout2.addView(this.h, vxe.o(-1, -2));
            this.h.setOnClickListener(new hnb(this, context, (byte) 3));
            nqb nqbVar5 = new nqb(context);
            this.n = nqbVar5;
            nqbVar5.setText(gl.T2(ue6.M0(2131743443, null)));
            cub.Z(this.n, context, 2131231236, i5);
            linearLayout2.addView(this.n, vxe.o(-1, -2));
        } else {
            cub.Z(nqbVar4, context, 2131231236, i5);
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
        hd hdVar;
        hd hdVar2;
        int i3 = or7.L2;
        ctb ctbVar = this.K;
        dtb dtbVar = this.J;
        if (i == i3) {
            dtb dtbVar2 = (dtb) objArr[0];
            ctb ctbVar2 = (ctb) objArr[1];
            if (dtbVar2 == dtbVar && ctbVar2 == ctbVar && (hdVar2 = this.r) != null) {
                try {
                    hdVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                etb.t(dtbVar, true, false);
                finishFragment();
            }
        } else if (i == or7.M2) {
            dtb dtbVar3 = (dtb) objArr[0];
            ctb ctbVar3 = (ctb) objArr[1];
            if (dtbVar3 == dtbVar && ctbVar3 == ctbVar && (hdVar = this.r) != null) {
                try {
                    hdVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                }
            }
        }
    }

    public final void e0() {
        if (!Z(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            ij.r0(this, ue6.M0(2131743833, null), ue6.M0(2131743820, null), null);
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
            dtb dtbVar = this.J;
            dtbVar.a = obj;
            dtbVar.G.slug = this.a.getText().toString();
            etb.v1(dtbVar, true, true, true);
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
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatetheme, new gxa(this, updatetheme, (byte) 15), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new st0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void f0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        nqb nqbVar = this.e;
        boolean z = this.I;
        if (isEmpty) {
            nqbVar.setVisibility(8);
            nqb nqbVar2 = this.d;
            if (z) {
                cub.Z(nqbVar2, getParentActivity(), 2131231235, etb.b7);
                return;
            } else {
                cub.Z(nqbVar2, getParentActivity(), 2131231236, etb.b7);
                return;
            }
        }
        nqbVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        nqb nqbVar3 = this.d;
        if (z) {
            cub.Z(nqbVar3, getParentActivity(), 2131231237, etb.b7);
        } else {
            nqbVar3.setBackgroundDrawable(null);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.k6));
        arrayList.add(new eub(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.l6));
        arrayList.add(new eub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Vc));
        arrayList.add(new eub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Wc));
        arrayList.add(new eub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Ld));
        arrayList.add(new eub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Rb));
        arrayList.add(new eub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Nd));
        arrayList.add(new eub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Tb));
        arrayList.add(new eub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Pd));
        arrayList.add(new eub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Ub));
        arrayList.add(new eub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Rd));
        arrayList.add(new eub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Wb));
        arrayList.add(new eub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.ee));
        arrayList.add(new eub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.jc));
        arrayList.add(new eub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.fe));
        arrayList.add(new eub(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.ec));
        return arrayList;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, or7.L2);
        getNotificationCenter().b(this, or7.M2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, or7.L2);
        getNotificationCenter().n(this, or7.M2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!fg7.e1().getBoolean("view_animations", true) && this.I) {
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
                cub.l(editTextBoldCursor, 30, etb.G6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                cub.l(editTextBoldCursor2, 30, etb.G6, null);
            }
        } catch (Exception e) {
            zd4.g(e, true);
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
