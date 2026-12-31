package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class vg2 extends e {
    public static final int Y = -2;
    public static final int Z = -3;
    public static final int a0 = -4;
    public static final int b0 = -5;
    public static final int c0 = -6;
    public static final int d0 = -7;
    public static final int e0 = -8;
    public static final int f0 = -9;
    public static final int g0 = -10;
    public static final int h0 = -11;
    public static final int i0 = -12;
    public static final int j0 = -13;
    public static final int k0 = -14;
    public static final int l0 = -15;
    public static final int m0 = -16;
    public static final int n0 = -17;
    public static final int o0 = -18;
    public static final int p0 = -19;
    public static final int q0 = -20;
    public static final int r0 = -21;
    public String H;
    public int I;
    public final og2 J;
    public aed K;
    public hub L;
    public boolean M;
    public knb N;
    public boolean O;
    public boolean P;
    public s8d Q;
    public final LongSparseArray R;
    public int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public soa a;
    public ug2 b;
    public pgf c;
    public sz9 d;
    public FrameLayout e;
    public EditTextBoldCursor f;
    public View h;
    public c6 n;
    public TextView r;
    public ImageView s;
    public z51 w;
    public boolean x;
    public boolean y;

    public vg2() {
        super(null);
        this.I = 0;
        this.J = new og2(this, (byte) 4);
        ?? tLObject = new TLObject();
        tLObject.reply = true;
        tLObject.read_messages = true;
        tLObject.delete_sent_messages = true;
        tLObject.delete_received_messages = true;
        this.N = tLObject;
        this.Q = null;
        this.R = new LongSparseArray();
        this.S = -4;
        this.T = true;
        this.U = false;
        this.V = false;
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        jnb jnbVar;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(rf6.M0(2131752726, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 0));
        this.a = this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
        f0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        new LinearLayout(getParentActivity()).setOrientation(0);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
        this.f = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 17.0f);
        bwe.D(this.f, ave.B6, null);
        EditTextBoldCursor editTextBoldCursor2 = this.f;
        int i4 = ave.A6;
        bwe.X(editTextBoldCursor2, i4, null);
        this.f.setBackgroundDrawable(null);
        this.f.setMaxLines(1);
        this.f.setLines(1);
        this.f.setPadding(0, 0, 0, 0);
        this.f.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor3 = this.f;
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor3.setGravity(i | 48);
        this.f.setInputType(180224);
        this.f.setImeOptions(6);
        this.f.setHint(rf6.M0(2131752759, null));
        bwe.v(this.f, i4, null);
        this.f.setCursorSize(pm.M(19.0f));
        this.f.setCursorWidth(1.5f);
        this.f.setOnEditorActionListener(new u6(this, (byte) 9));
        this.f.addTextChangedListener(new u(this, (byte) 17));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        frameLayout2.addView(this.f, g2i.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.e;
        int i5 = ave.X5;
        bwe.h(i5, getResourceProvider(), frameLayout3);
        View view = new View(context);
        this.h = view;
        bwe.h(ave.X6, getResourceProvider(), view);
        FrameLayout frameLayout4 = this.e;
        View view2 = this.h;
        float f = 1.0f / pm.p;
        boolean z = rf6.a0;
        if (z) {
            i2 = 0;
        } else {
            i2 = 21;
        }
        float f2 = i2;
        if (z) {
            i3 = 21;
        } else {
            i3 = 0;
        }
        frameLayout4.addView(view2, g2i.d(-1, f, 87, f2, 0.0f, i3, 0.0f));
        c6 c6Var = new c6(context, (byte) 8);
        this.n = c6Var;
        bwe.h(i5, getResourceProvider(), c6Var);
        TextView textView = new TextView(context);
        this.r = textView;
        textView.setText(rf6.M0(2131752754, null));
        this.r.setTextSize(1, 14.0f);
        TextView textView2 = this.r;
        int i6 = ave.t6;
        bwe.X(textView2, i6, getResourceProvider());
        this.n.addView(this.r, g2i.e(-2, -2, 17));
        this.s = new ImageView(context);
        ug2 ug2Var = new ug2(getThemedColor(i6));
        this.s.setScaleType(ImageView.ScaleType.CENTER);
        this.s.setImageDrawable(ug2Var);
        this.b = ug2Var;
        this.n.addView(this.s, g2i.e(-2, -2, 17));
        this.s.setAlpha(0.0f);
        this.s.setTranslationY(pm.M(8.0f));
        sz9 sz9Var = new sz9(true);
        this.d = sz9Var;
        sz9Var.a = new tm6(this, (byte) 21);
        z51 z51Var = new z51(this, new og2(this, (byte) 3));
        this.w = z51Var;
        hub hubVar = this.L;
        if (hubVar == null) {
            jnbVar = null;
        } else {
            jnbVar = hubVar.recipients;
        }
        z51Var.i(jnbVar);
        pgf pgfVar = new pgf(this, new z82(this, (byte) 5), new rg2(this, (byte) 3), null);
        this.c = pgfVar;
        pgfVar.z1();
        this.c.setSectionsDrawBackground(true);
        pgf pgfVar2 = this.c;
        pgfVar2.j3.r = false;
        frameLayout.addView(pgfVar2, g2i.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void e0(int i, boolean z, final Runnable runnable) {
        if (!this.O && i == k0 && z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = rf6.M0(2131752730, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = pm.X2(rf6.a0(null, null, 2131752731, iif.p(this.Q)));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            alertDialog$Builder.j(rf6.M0(2131754237, null), new te(this) {
                public final vg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void q(bf bfVar2, int i2) {
                    byte b = r3;
                    Runnable runnable2 = runnable;
                    vg2 vg2Var = this.b;
                    switch (b) {
                        case 0:
                            vg2Var.O = true;
                            runnable2.run();
                            return;
                        default:
                            vg2Var.P = true;
                            runnable2.run();
                            return;
                    }
                }
            });
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        } else if (!this.P && z && (i == n0 || i == o0 || i == p0 || i == q0)) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M02 = rf6.M0(2131752730, null);
            bf bfVar2 = alertDialog$Builder2.a;
            bfVar2.V = M02;
            bfVar2.X = pm.X2(rf6.a0(null, null, 2131752744, iif.p(this.Q)));
            alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
            alertDialog$Builder2.j(rf6.M0(2131754237, null), new te(this) {
                public final vg2 b;

                {
                    this.b = this;
                }

                @Override
                public final void q(bf bfVar22, int i2) {
                    byte b = r3;
                    Runnable runnable2 = runnable;
                    vg2 vg2Var = this.b;
                    switch (b) {
                        case 0:
                            vg2Var.O = true;
                            runnable2.run();
                            return;
                        default:
                            vg2Var.P = true;
                            runnable2.run();
                            return;
                    }
                }
            });
            alertDialog$Builder2.c(-1);
            alertDialog$Builder2.o();
        } else {
            runnable.run();
        }
    }

    public final void f0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(i0(), z);
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.c;
    }

    public final boolean i0() {
        boolean z;
        boolean z2;
        long j;
        z51 z51Var;
        if (this.X) {
            s8d s8dVar = this.Q;
            if (s8dVar != null) {
                z = true;
            } else {
                z = false;
            }
            hub hubVar = this.L;
            if (hubVar != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                long j2 = 0;
                if (s8dVar == null) {
                    j = 0;
                } else {
                    j = s8dVar.id;
                }
                if (hubVar != null) {
                    j2 = hubVar.bot_id;
                }
                if (j != j2 || (s8dVar != null && (!this.N.equals(hubVar.rights) || ((z51Var = this.w) != null && z51Var.g())))) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TLObject tLObject) {
        gg7.w1(this.currentAccount).d4((g8d) tLObject, false);
    }

    public final void k0(jxb jxbVar, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, s8d s8dVar) {
        e T;
        if (jxbVar != null) {
            this.a.b(false);
            j41.c0(jxbVar);
        } else if (loa.d(flb.boolFalse, tLObject)) {
            this.a.b(false);
            loa.v(null, 2131743292, j41.b0(this), null);
        } else {
            if (tLObject instanceof g8d) {
                Utilities.d.b(new sa2(this, tLObject, (byte) 18));
            }
            int i = iArr[0] + 1;
            iArr[0] = i;
            if (i == arrayList.size()) {
                e51.a(this.currentAccount).b();
                gg7 messagesController = getMessagesController();
                messagesController.n1.clear();
                messagesController.u1.clear();
                finishFragment();
                if (z && s8dVar != null) {
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        j41.b0(T2).Q(2131623990, 36, rf6.a0(null, null, 2131752760, iif.r(s8dVar))).j();
                    }
                } else if (s8dVar != null && (T = LaunchActivity.T()) != null) {
                    j41.b0(T).Q(2131623990, 36, rf6.a0(null, null, 2131752727, iif.r(s8dVar))).j();
                }
            }
        }
    }

    public final void l0(aff affVar, final View view) {
        if (affVar.g && !this.w.h(affVar)) {
            int i = affVar.d;
            if (i == -1) {
                z51 z51Var = this.w;
                this.M = true;
                z51Var.h = true;
                this.c.j3.O(true);
                f0(true);
            } else if (i == Y) {
                z51 z51Var2 = this.w;
                this.M = false;
                z51Var2.h = false;
                this.c.j3.O(true);
                f0(true);
            } else if (i == Z) {
                this.Q = null;
                this.c.j3.O(true);
                f0(true);
            } else if (affVar.a == 13) {
                s8d s8dVar = (s8d) this.R.get(affVar.y);
                if (s8dVar != null) {
                    if (!s8dVar.bot_business) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                        String M0 = rf6.M0(2131752752, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = pm.X2(rf6.M0(2131752753, null));
                        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                        showDialog(bfVar);
                        return;
                    }
                    this.Q = s8dVar;
                    pm.x1(this.f);
                    this.c.j3.O(true);
                    f0(true);
                }
            } else if (i == a0) {
                boolean z = !this.T;
                this.T = z;
                ((ure) view).setChecked(z);
                this.c.j3.O(true);
            } else if (i == b0) {
                int i2 = -this.S;
                this.S = i2;
                pm.F3(i2, view, null);
            } else if (i == c0) {
                knb knbVar = this.N;
                boolean z2 = !knbVar.reply;
                knbVar.reply = z2;
                ((bh2) view).c(z2, true);
                this.c.j3.O(true);
                f0(true);
            } else if (i == d0) {
                knb knbVar2 = this.N;
                boolean z3 = !knbVar2.read_messages;
                knbVar2.read_messages = z3;
                ((bh2) view).c(z3, true);
                this.c.j3.O(true);
                f0(true);
            } else if (i == e0) {
                knb knbVar3 = this.N;
                boolean z4 = !knbVar3.delete_sent_messages;
                knbVar3.delete_sent_messages = z4;
                ((bh2) view).c(z4, true);
                this.c.j3.O(true);
                f0(true);
            } else if (i == f0) {
                knb knbVar4 = this.N;
                boolean z5 = !knbVar4.delete_received_messages;
                knbVar4.delete_received_messages = z5;
                ((bh2) view).c(z5, true);
                this.c.j3.O(true);
                f0(true);
            } else if (i == g0) {
                boolean z6 = !this.U;
                this.U = z6;
                ((ure) view).setChecked(z6);
                this.c.j3.O(true);
            } else if (i == h0) {
                knb knbVar5 = this.N;
                boolean z7 = !knbVar5.edit_name;
                knbVar5.edit_name = z7;
                ((bh2) view).c(z7, true);
                this.c.j3.O(true);
                f0(true);
            } else if (i == i0) {
                knb knbVar6 = this.N;
                boolean z8 = !knbVar6.edit_bio;
                knbVar6.edit_bio = z8;
                ((bh2) view).c(z8, true);
                this.c.j3.O(true);
                f0(true);
            } else if (i == j0) {
                knb knbVar7 = this.N;
                boolean z9 = !knbVar7.edit_profile_photo;
                knbVar7.edit_profile_photo = z9;
                ((bh2) view).c(z9, true);
                this.c.j3.O(true);
                f0(true);
            } else if (i == k0) {
                e0(i, !this.N.edit_username, new Runnable(this) {
                    public final vg2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        View view2 = view;
                        vg2 vg2Var = this.b;
                        vg2Var.getClass();
                        switch (b) {
                            case 0:
                                knb knbVar8 = vg2Var.N;
                                boolean z10 = !knbVar8.view_gifts;
                                knbVar8.view_gifts = z10;
                                ((bh2) view2).c(z10, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 1:
                                knb knbVar9 = vg2Var.N;
                                boolean z11 = !knbVar9.sell_gifts;
                                knbVar9.sell_gifts = z11;
                                ((bh2) view2).c(z11, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 2:
                                knb knbVar10 = vg2Var.N;
                                boolean z12 = !knbVar10.change_gift_settings;
                                knbVar10.change_gift_settings = z12;
                                ((bh2) view2).c(z12, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 3:
                                knb knbVar11 = vg2Var.N;
                                boolean z13 = !knbVar11.transfer_and_upgrade_gifts;
                                knbVar11.transfer_and_upgrade_gifts = z13;
                                ((bh2) view2).c(z13, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 4:
                                knb knbVar12 = vg2Var.N;
                                boolean z14 = !knbVar12.transfer_stars;
                                knbVar12.transfer_stars = z14;
                                ((bh2) view2).c(z14, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            default:
                                knb knbVar13 = vg2Var.N;
                                boolean z15 = !knbVar13.edit_username;
                                knbVar13.edit_username = z15;
                                ((bh2) view2).c(z15, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                        }
                    }
                });
            } else if (i == l0) {
                boolean z10 = !this.V;
                this.V = z10;
                ((ure) view).setChecked(z10);
                this.c.j3.O(true);
            } else if (i == m0) {
                e0(i, !this.N.view_gifts, new Runnable(this) {
                    public final vg2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        View view2 = view;
                        vg2 vg2Var = this.b;
                        vg2Var.getClass();
                        switch (b) {
                            case 0:
                                knb knbVar8 = vg2Var.N;
                                boolean z102 = !knbVar8.view_gifts;
                                knbVar8.view_gifts = z102;
                                ((bh2) view2).c(z102, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 1:
                                knb knbVar9 = vg2Var.N;
                                boolean z11 = !knbVar9.sell_gifts;
                                knbVar9.sell_gifts = z11;
                                ((bh2) view2).c(z11, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 2:
                                knb knbVar10 = vg2Var.N;
                                boolean z12 = !knbVar10.change_gift_settings;
                                knbVar10.change_gift_settings = z12;
                                ((bh2) view2).c(z12, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 3:
                                knb knbVar11 = vg2Var.N;
                                boolean z13 = !knbVar11.transfer_and_upgrade_gifts;
                                knbVar11.transfer_and_upgrade_gifts = z13;
                                ((bh2) view2).c(z13, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 4:
                                knb knbVar12 = vg2Var.N;
                                boolean z14 = !knbVar12.transfer_stars;
                                knbVar12.transfer_stars = z14;
                                ((bh2) view2).c(z14, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            default:
                                knb knbVar13 = vg2Var.N;
                                boolean z15 = !knbVar13.edit_username;
                                knbVar13.edit_username = z15;
                                ((bh2) view2).c(z15, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                        }
                    }
                });
            } else if (i == n0) {
                e0(i, !this.N.sell_gifts, new Runnable(this) {
                    public final vg2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        View view2 = view;
                        vg2 vg2Var = this.b;
                        vg2Var.getClass();
                        switch (b) {
                            case 0:
                                knb knbVar8 = vg2Var.N;
                                boolean z102 = !knbVar8.view_gifts;
                                knbVar8.view_gifts = z102;
                                ((bh2) view2).c(z102, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 1:
                                knb knbVar9 = vg2Var.N;
                                boolean z11 = !knbVar9.sell_gifts;
                                knbVar9.sell_gifts = z11;
                                ((bh2) view2).c(z11, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 2:
                                knb knbVar10 = vg2Var.N;
                                boolean z12 = !knbVar10.change_gift_settings;
                                knbVar10.change_gift_settings = z12;
                                ((bh2) view2).c(z12, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 3:
                                knb knbVar11 = vg2Var.N;
                                boolean z13 = !knbVar11.transfer_and_upgrade_gifts;
                                knbVar11.transfer_and_upgrade_gifts = z13;
                                ((bh2) view2).c(z13, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 4:
                                knb knbVar12 = vg2Var.N;
                                boolean z14 = !knbVar12.transfer_stars;
                                knbVar12.transfer_stars = z14;
                                ((bh2) view2).c(z14, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            default:
                                knb knbVar13 = vg2Var.N;
                                boolean z15 = !knbVar13.edit_username;
                                knbVar13.edit_username = z15;
                                ((bh2) view2).c(z15, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                        }
                    }
                });
            } else if (i == o0) {
                e0(i, !this.N.change_gift_settings, new Runnable(this) {
                    public final vg2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        View view2 = view;
                        vg2 vg2Var = this.b;
                        vg2Var.getClass();
                        switch (b) {
                            case 0:
                                knb knbVar8 = vg2Var.N;
                                boolean z102 = !knbVar8.view_gifts;
                                knbVar8.view_gifts = z102;
                                ((bh2) view2).c(z102, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 1:
                                knb knbVar9 = vg2Var.N;
                                boolean z11 = !knbVar9.sell_gifts;
                                knbVar9.sell_gifts = z11;
                                ((bh2) view2).c(z11, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 2:
                                knb knbVar10 = vg2Var.N;
                                boolean z12 = !knbVar10.change_gift_settings;
                                knbVar10.change_gift_settings = z12;
                                ((bh2) view2).c(z12, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 3:
                                knb knbVar11 = vg2Var.N;
                                boolean z13 = !knbVar11.transfer_and_upgrade_gifts;
                                knbVar11.transfer_and_upgrade_gifts = z13;
                                ((bh2) view2).c(z13, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 4:
                                knb knbVar12 = vg2Var.N;
                                boolean z14 = !knbVar12.transfer_stars;
                                knbVar12.transfer_stars = z14;
                                ((bh2) view2).c(z14, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            default:
                                knb knbVar13 = vg2Var.N;
                                boolean z15 = !knbVar13.edit_username;
                                knbVar13.edit_username = z15;
                                ((bh2) view2).c(z15, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                        }
                    }
                });
            } else if (i == p0) {
                e0(i, !this.N.transfer_and_upgrade_gifts, new Runnable(this) {
                    public final vg2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        View view2 = view;
                        vg2 vg2Var = this.b;
                        vg2Var.getClass();
                        switch (b) {
                            case 0:
                                knb knbVar8 = vg2Var.N;
                                boolean z102 = !knbVar8.view_gifts;
                                knbVar8.view_gifts = z102;
                                ((bh2) view2).c(z102, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 1:
                                knb knbVar9 = vg2Var.N;
                                boolean z11 = !knbVar9.sell_gifts;
                                knbVar9.sell_gifts = z11;
                                ((bh2) view2).c(z11, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 2:
                                knb knbVar10 = vg2Var.N;
                                boolean z12 = !knbVar10.change_gift_settings;
                                knbVar10.change_gift_settings = z12;
                                ((bh2) view2).c(z12, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 3:
                                knb knbVar11 = vg2Var.N;
                                boolean z13 = !knbVar11.transfer_and_upgrade_gifts;
                                knbVar11.transfer_and_upgrade_gifts = z13;
                                ((bh2) view2).c(z13, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 4:
                                knb knbVar12 = vg2Var.N;
                                boolean z14 = !knbVar12.transfer_stars;
                                knbVar12.transfer_stars = z14;
                                ((bh2) view2).c(z14, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            default:
                                knb knbVar13 = vg2Var.N;
                                boolean z15 = !knbVar13.edit_username;
                                knbVar13.edit_username = z15;
                                ((bh2) view2).c(z15, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                        }
                    }
                });
            } else if (i == q0) {
                e0(i, !this.N.transfer_stars, new Runnable(this) {
                    public final vg2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        View view2 = view;
                        vg2 vg2Var = this.b;
                        vg2Var.getClass();
                        switch (b) {
                            case 0:
                                knb knbVar8 = vg2Var.N;
                                boolean z102 = !knbVar8.view_gifts;
                                knbVar8.view_gifts = z102;
                                ((bh2) view2).c(z102, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 1:
                                knb knbVar9 = vg2Var.N;
                                boolean z11 = !knbVar9.sell_gifts;
                                knbVar9.sell_gifts = z11;
                                ((bh2) view2).c(z11, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 2:
                                knb knbVar10 = vg2Var.N;
                                boolean z12 = !knbVar10.change_gift_settings;
                                knbVar10.change_gift_settings = z12;
                                ((bh2) view2).c(z12, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 3:
                                knb knbVar11 = vg2Var.N;
                                boolean z13 = !knbVar11.transfer_and_upgrade_gifts;
                                knbVar11.transfer_and_upgrade_gifts = z13;
                                ((bh2) view2).c(z13, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            case 4:
                                knb knbVar12 = vg2Var.N;
                                boolean z14 = !knbVar12.transfer_stars;
                                knbVar12.transfer_stars = z14;
                                ((bh2) view2).c(z14, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                            default:
                                knb knbVar13 = vg2Var.N;
                                boolean z15 = !knbVar13.edit_username;
                                knbVar13.edit_username = z15;
                                ((bh2) view2).c(z15, true);
                                vg2Var.c.j3.O(true);
                                vg2Var.f0(true);
                                return;
                        }
                    }
                });
            } else if (i == r0) {
                e0(i, !this.N.manage_stories, new og2(this, (byte) 0));
            }
        }
    }

    public final void m0() {
        boolean z;
        s8d s8dVar;
        hub hubVar;
        if (!this.a.y.f) {
            if (!i0()) {
                finishFragment();
            } else if (this.w.k(this.c)) {
                s8d s8dVar2 = this.Q;
                if (s8dVar2 != null && ((hubVar = this.L) == null || hubVar.bot_id != s8dVar2.id)) {
                    z = true;
                } else {
                    z = false;
                }
                ArrayList arrayList = new ArrayList();
                hub hubVar2 = this.L;
                if (hubVar2 != null && ((s8dVar = this.Q) == null || hubVar2.bot_id != s8dVar.id)) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.deleted = true;
                    tLMethod.bot = getMessagesController().s1(this.L.bot_id);
                    tLMethod.recipients = new xzb();
                    arrayList.add(tLMethod);
                }
                if (this.Q != null) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.deleted = false;
                    tLMethod2.rights = this.N;
                    tLMethod2.bot = getMessagesController().u1(this.Q);
                    tLMethod2.recipients = this.w.b();
                    arrayList.add(tLMethod2);
                    hub hubVar3 = this.L;
                    if (hubVar3 != null) {
                        hubVar3.bot_id = this.Q.id;
                        hubVar3.recipients = this.w.c();
                        this.L.rights = this.N;
                    }
                }
                if (arrayList.isEmpty()) {
                    finishFragment();
                    return;
                }
                int[] iArr = {0};
                for (int i = 0; i < arrayList.size(); i++) {
                    getConnectionsManager().sendRequest((TLMethod) arrayList.get(i), new pg2(this, iArr, arrayList, z, s8dVar2, (byte) 0));
                }
            }
        }
    }

    public final void n0() {
        boolean z;
        float f;
        float f2;
        boolean z2 = this.x;
        boolean e = this.d.e();
        boolean z3 = true;
        LongSparseArray longSparseArray = this.R;
        if (!e && !this.y && longSparseArray.size() <= 0) {
            z = false;
        } else {
            z = true;
        }
        if (z2 != z) {
            if (!this.d.e() && !this.y && longSparseArray.size() <= 0) {
                z3 = false;
            }
            this.x = z3;
            ViewPropertyAnimator animate = this.r.animate();
            float f3 = 1.0f;
            float f4 = 0.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            if (z3) {
                f2 = -pm.M(8.0f);
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator duration = alpha.translationY(f2).setDuration(320L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).start();
            ViewPropertyAnimator animate2 = this.s.animate();
            if (!z3) {
                f3 = 0.0f;
            }
            ViewPropertyAnimator alpha2 = animate2.alpha(f3);
            if (!z3) {
                f4 = pm.M(8.0f);
            }
            alpha2.translationY(f4).setDuration(320L).setInterpolator(t43Var).start();
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (i0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = rf6.M0(2131743248, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131752729, null);
                alertDialog$Builder.j(rf6.M0(2131754169, null), new rg2(this, (byte) 0));
                alertDialog$Builder.g(rf6.M0(2131747112, null), new rg2(this, (byte) 1));
                showDialog(bfVar);
                return false;
            }
        } else if (this.Q != null || i0() || (this.d.d.isEmpty() && this.d.e.isEmpty())) {
            return super.onBackPressed(z);
        } else {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = rf6.M0(2131752755, null);
                bf bfVar2 = alertDialog$Builder2.a;
                bfVar2.V = M02;
                bfVar2.X = rf6.M0(2131752756, null);
                alertDialog$Builder2.j(rf6.M0(2131752757, null), new rg2(this, (byte) 2));
                alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                showDialog(bfVar2);
            }
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        if (!this.W && !this.X) {
            this.W = true;
            e51.a(this.currentAccount).c(new af2(this, (byte) 24));
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            ug2 ug2Var = this.b;
            if (ug2Var != null) {
                ug2Var.b(getThemedColor(ave.t6));
                ImageView imageView = this.s;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
