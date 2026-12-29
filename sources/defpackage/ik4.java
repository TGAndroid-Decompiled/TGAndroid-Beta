package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
public final class ik4 extends e {
    public int H;
    public int I;
    public ArrayList J;
    public ArrayList K;
    public final LongSparseIntArray L;
    public yj4 M;
    public zj4 N;
    public dk4 O;
    public final ArrayList P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final ArrayList T;
    public float U;
    public an5 V;
    public boolean W;
    public ga4 X;
    public int Y;
    public int Z;
    public ov a;
    public int a0;
    public fk4 b;
    public jva c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final sj7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public ik4(sj7 sj7Var, ArrayList arrayList) {
        super(null);
        sj7 sj7Var2;
        this.d = -1;
        this.y = true;
        this.P = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = -5.0f;
        this.r = sj7Var;
        if (sj7Var == null) {
            sj7 sj7Var3 = new sj7();
            this.r = sj7Var3;
            sj7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().O0.get(this.r.a);
                sj7Var2 = this.r;
                if (obj == null) {
                    break;
                }
                sj7Var2.a++;
            }
            sj7Var2.b = "";
            sj7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(nm.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = oz3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = dc7.Q5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        cn.r(this.currentAccount, z);
        sj7 sj7Var4 = this.r;
        this.H = sj7Var4.g;
        this.I = sj7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.J = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.K = new ArrayList(this.r.i);
        this.L = this.r.j.clone();
    }

    public static void D0(sj7 sj7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (sj7Var.g != i || z4) {
            sj7Var.e = -1;
            if (z5) {
                sj7Var.d = -1;
            }
        }
        sj7Var.g = i;
        sj7Var.b = str;
        sj7Var.c = arrayList;
        sj7Var.m = i2;
        sj7Var.i = arrayList3;
        sj7Var.h = arrayList2;
        sj7Var.n = z;
        if (z2) {
            mk7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.u4;
            ArrayList arrayList4 = messagesController.L0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = 254;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((sj7) messagesController.L0.get(i4)).f);
                }
                sj7Var.f = i3 - 1;
                boolean d = ((sj7) messagesController.L0.get(0)).d();
                ArrayList arrayList5 = messagesController.L0;
                if (d) {
                    arrayList5.add(1, sj7Var);
                } else {
                    arrayList5.add(0, sj7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((sj7) messagesController.L0.get(i6)).f);
                }
                sj7Var.f = i5 + 1;
                messagesController.L0.add(sj7Var);
            }
            messagesController.O0.put(sj7Var.a, sj7Var);
            int i7 = sj7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.P4();
            }
            if (hashSet.contains(0)) {
                messagesController.m5(null);
            }
            if (messagesController.L0.size() == 1 && apa.m(messagesController.currentAccount) != 5) {
                apa.n1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", apa.n1).apply();
            }
            messagesController.t3();
        } else {
            eVar.getMessagesController().K3(sj7Var);
        }
        cn7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.b(new kz6(messagesStorage, sj7Var, z3, (byte) 5));
        if (z3) {
            d7e d7eVar = new d7e();
            ArrayList V0 = eVar.getMessagesController().V0();
            int size3 = V0.size();
            for (int i8 = 0; i8 < size3; i8 = zt6.g(((sj7) V0.get(i8)).a, i8, 1, d7eVar.order)) {
            }
            eVar.getConnectionsManager().sendRequest(d7eVar, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void F0(TLRPC.TL_error tL_error, e eVar, v41 v41Var) {
        if (tL_error != null && !TextUtils.isEmpty(tL_error.text)) {
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                new kb6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
                mob.w(null, 2131750571, v41Var, null);
            } else if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                mob.w(null, 2131750570, v41Var, null);
            } else if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                new kb6(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                new kb6(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                new kb6(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
                mob.w(null, 2131747745, v41Var, null);
            } else if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
                new kb6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
                new kb6(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else {
                mob.w(null, 2131743294, v41Var, null);
            }
        }
    }

    public static void H0(final sj7 sj7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        ze zeVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            ze zeVar2 = new ze(3, null, eVar.getParentActivity());
            zeVar2.m0 = false;
            zeVar2.show();
            zeVar = zeVar2;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.id = sj7Var.a;
        h0c h0cVar = new h0c();
        tLMethod.filter = h0cVar;
        int i5 = mk7.A5;
        h0cVar.contacts = (i & 1) != 0;
        h0cVar.non_contacts = (i & 2) != 0;
        h0cVar.groups = (i & 4) != 0;
        h0cVar.broadcasts = (i & 8) != 0;
        h0cVar.bots = (i & 16) != 0;
        h0cVar.exclude_muted = (i & 32) != 0;
        h0cVar.exclude_read = (i & 64) != 0;
        h0cVar.exclude_archived = (i & 128) != 0;
        h0cVar.id = sj7Var.a;
        h0cVar.title = new TLRPC.TL_textWithEntities();
        h0c h0cVar2 = tLMethod.filter;
        TLRPC.TL_textWithEntities tL_textWithEntities = h0cVar2.title;
        tL_textWithEntities.text = str;
        tL_textWithEntities.entities = arrayList;
        h0cVar2.title_noanimate = z;
        int i6 = h0cVar2.flags;
        if (i2 < 0) {
            h0cVar2.flags = i6 & (-134217729);
            h0cVar2.color = 0;
        } else {
            h0cVar2.flags = i6 | 134217728;
            h0cVar2.color = i2;
        }
        mk7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!gj3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new hj4(longSparseIntArray, (byte) 0));
        }
        int i8 = 0;
        while (i8 < i3) {
            h0c h0cVar3 = tLMethod.filter;
            if (i8 == 0) {
                arrayList4 = h0cVar3.include_peers;
                arrayList5 = arrayList2;
            } else if (i8 == 1) {
                arrayList4 = h0cVar3.exclude_peers;
                arrayList5 = arrayList3;
            } else {
                arrayList4 = h0cVar3.pinned_peers;
                arrayList5 = arrayList6;
            }
            int size2 = arrayList5.size();
            while (i4 < size2) {
                ArrayList arrayList7 = arrayList5;
                Long l = (Long) arrayList7.get(i4);
                ze zeVar3 = zeVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !gj3.B(longValue)) {
                    if (longValue > 0) {
                        k2d b2 = messagesController.b2(l);
                        if (b2 != null) {
                            ?? tLObject = new TLObject();
                            tLObject.user_id = longValue;
                            tLObject.access_hash = b2.access_hash;
                            arrayList4.add(tLObject);
                        }
                    } else {
                        long j = -longValue;
                        bxb O0 = messagesController.O0(Long.valueOf(j));
                        if (O0 != null) {
                            if (qe2.T(O0)) {
                                ?? tLObject2 = new TLObject();
                                tLObject2.channel_id = j;
                                tLObject2.access_hash = O0.access_hash;
                                arrayList4.add(tLObject2);
                            } else {
                                ?? tLObject3 = new TLObject();
                                tLObject3.chat_id = j;
                                arrayList4.add(tLObject3);
                            }
                        }
                    }
                }
                i4++;
                zeVar = zeVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final ze zeVar4 = zeVar;
        eVar.getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject4, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final ze zeVar5 = zeVar4;
                final sj7 sj7Var2 = sj7Var;
                final int i10 = i;
                final String str2 = str;
                final ArrayList arrayList8 = arrayList;
                final boolean z8 = z;
                final int i11 = i2;
                final ArrayList arrayList9 = arrayList2;
                final ArrayList arrayList10 = arrayList3;
                final boolean z9 = z2;
                final boolean z10 = z3;
                final boolean z11 = z4;
                final boolean z12 = z5;
                final e eVar2 = eVar;
                final Runnable runnable2 = runnable;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (z13) {
                            ze zeVar6 = zeVar5;
                            if (zeVar6 != null) {
                                try {
                                    zeVar6.dismiss();
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                }
                            }
                            ik4.D0(sj7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
                        } else if (runnable3 != null) {
                            runnable3.run();
                        }
                    }
                });
            }
        });
        if (z6) {
            return;
        }
        D0(sj7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public static CharSequence M0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            SharedPreferences g1 = mk7.g1();
            if (!g1.getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = h50.e(context, 2131232284);
                    e.setBounds(0, -nm.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - nm.M(8.0f));
                    spannableString.setSpan(new ImageSpan(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = h50.e(context, 2131232282);
                    Drawable e3 = h50.e(context, 2131232283);
                    int v0 = yle.v0(null, yle.Ci, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(v0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(yle.v0(null, yle.Bi, false), mode));
                    wo2 wo2Var = new wo2(e2, e3);
                    wo2Var.setBounds(0, 0, wo2Var.getIntrinsicWidth(), wo2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(wo2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static boolean r0(bxb bxbVar) {
        if (!qe2.y(3, bxbVar)) {
            if (!qe2.t0(bxbVar) || bxbVar.join_request) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean v0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            nn[] nnVarArr = (nn[]) spanned.getSpans(0, spanned.length(), nn.class);
            if (nnVarArr != null && nnVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public final void A0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite == null) {
            return;
        }
        int i = 0;
        while (true) {
            arrayList = this.P;
            if (i < arrayList.size()) {
                if (TextUtils.equals(((TL_chatlists.TL_exportedChatlistInvite) arrayList.get(i)).url, tL_exportedChatlistInvite.url)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i < 0) {
            arrayList.add(tL_exportedChatlistInvite);
        } else {
            arrayList.set(i, tL_exportedChatlistInvite);
        }
        K0();
    }

    public final void B0(int i, boolean z) {
        sj7 sj7Var;
        if (!this.W && (sj7Var = this.r) != null && sj7Var.c() && sj7Var.e()) {
            this.W = true;
            this.X = new ga4(this, z, i, (byte) 1);
            if (getLayoutContainer() != null) {
                this.X.run();
                this.X = null;
            }
        }
    }

    public final void C0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        int size;
        int i;
        if (arrayList != null) {
            i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!arrayList2.contains(arrayList.get(i2))) {
                    i++;
                }
            }
            size = 0;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                if (!arrayList.contains(arrayList2.get(i3))) {
                    size++;
                }
            }
        } else {
            size = arrayList2.size();
            i = 0;
        }
        if (z) {
            if (size > 0 && size > i) {
                B0(size, true);
            } else if (i > 0) {
                B0(i, false);
            }
        } else if (size > 0) {
            B0(size, false);
        }
    }

    public final void E0() {
        an5 an5Var = this.V;
        if (an5Var != null) {
            an5Var.f(true);
            this.V = null;
        }
        G0(new kj4(this, (byte) 0), true);
    }

    public final void G0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        H0(this.r, this.H, charSequenceArr[0].toString(), getMediaDataController().Z(charSequenceArr, false, true), !this.y, this.I, this.J, this.K, this.L, this.s, false, this.h, true, z, this, new nj4(this, runnable, (byte) 1));
    }

    public final void I0(boolean z) {
        ArrayList arrayList;
        if (z) {
            arrayList = this.J;
        } else {
            arrayList = this.K;
        }
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(this.H, arrayList, z);
        usersSelectActivity.J = this.r.c();
        usersSelectActivity.n = new k61(this, z, (byte) 6);
        presentFragment(usersSelectActivity);
    }

    public final void J0(ak4 ak4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        ze zeVar = alertDialog$Builder.a;
        if (z) {
            zeVar.V = fj6.M0(2131750630, null);
            if (obj instanceof String) {
                zeVar.X = fj6.a0(null, null, 2131750631, charSequence);
            } else if (obj instanceof k2d) {
                zeVar.X = fj6.a0(null, null, 2131750629, charSequence);
            } else {
                zeVar.X = fj6.a0(null, null, 2131750632, charSequence);
            }
        } else {
            zeVar.V = fj6.M0(2131750635, null);
            if (obj instanceof String) {
                zeVar.X = fj6.a0(null, null, 2131750636, charSequence);
            } else if (obj instanceof k2d) {
                zeVar.X = fj6.a0(null, null, 2131750634, charSequence);
            } else {
                zeVar.X = fj6.a0(null, null, 2131750637, charSequence);
            }
        }
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.j(fj6.M0(2131744275, null), new ii(this, ak4Var, z, (byte) 8));
        showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            ane.X(textView, yle.k7, null);
        }
    }

    public final void K0() {
        String str;
        int i;
        String M0;
        int size;
        ArrayList arrayList;
        int size2;
        ArrayList arrayList2;
        int i2;
        ArrayList arrayList3 = this.S;
        arrayList3.clear();
        ArrayList arrayList4 = this.T;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        String M02 = fj6.M0(2131750656, null);
        if (v0(this.x)) {
            if (this.y) {
                i2 = 2131750658;
            } else {
                i2 = 2131750657;
            }
            str = fj6.M0(i2, null);
        } else {
            str = null;
        }
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final ik4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ik4 ik4Var = this.b;
                switch (b) {
                    case 0:
                        ik4Var.y0();
                        return;
                    case 1:
                        ik4Var.I0(true);
                        return;
                    case 2:
                        ik4Var.e = true;
                        ik4Var.K0();
                        return;
                    case 3:
                        ik4Var.I0(false);
                        return;
                    case 4:
                        ik4Var.f = true;
                        ik4Var.K0();
                        return;
                    default:
                        sj7 sj7Var = ik4Var.r;
                        if (sj7Var != null && sj7Var.c()) {
                            js4.X0(ik4Var, sj7Var.a, new jj4(ik4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ik4Var.getParentActivity());
                        String M03 = fj6.M0(2131750713, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M03;
                        zeVar.X = fj6.M0(2131750712, null);
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        alertDialog$Builder.j(fj6.M0(2131751521, null), new gj4(ik4Var, (byte) 2));
                        ik4Var.showDialog(zeVar);
                        TextView textView = (TextView) zeVar.d(-1);
                        if (textView != null) {
                            ane.X(textView, yle.k7, null);
                            return;
                        }
                        return;
                }
            }
        };
        ?? laVar = new la(11, false);
        laVar.d = M02;
        laVar.e = str;
        laVar.c = onClickListener;
        arrayList4.add(laVar);
        this.d = arrayList4.size();
        arrayList4.add(new la(2, false));
        arrayList4.add(ak4.d(null));
        String M03 = fj6.M0(2131750696, null);
        ?? laVar2 = new la(0, false);
        laVar2.d = M03;
        arrayList4.add(laVar2);
        ak4 b = ak4.b(2131232036, fj6.M0(2131750736, null), false);
        b.c = new View.OnClickListener(this) {
            public final ik4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                ik4 ik4Var = this.b;
                switch (b2) {
                    case 0:
                        ik4Var.y0();
                        return;
                    case 1:
                        ik4Var.I0(true);
                        return;
                    case 2:
                        ik4Var.e = true;
                        ik4Var.K0();
                        return;
                    case 3:
                        ik4Var.I0(false);
                        return;
                    case 4:
                        ik4Var.f = true;
                        ik4Var.K0();
                        return;
                    default:
                        sj7 sj7Var = ik4Var.r;
                        if (sj7Var != null && sj7Var.c()) {
                            js4.X0(ik4Var, sj7Var.a, new jj4(ik4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ik4Var.getParentActivity());
                        String M032 = fj6.M0(2131750713, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M032;
                        zeVar.X = fj6.M0(2131750712, null);
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        alertDialog$Builder.j(fj6.M0(2131751521, null), new gj4(ik4Var, (byte) 2));
                        ik4Var.showDialog(zeVar);
                        TextView textView = (TextView) zeVar.d(-1);
                        if (textView != null) {
                            ane.X(textView, yle.k7, null);
                            return;
                        }
                        return;
                }
            }
        };
        arrayList4.add(b);
        int i3 = this.H;
        int i4 = mk7.A5;
        if ((i3 & 1) != 0) {
            arrayList4.add(ak4.c(1, fj6.M0(2131750714, null), "contacts", true));
        }
        if ((this.H & 2) != 0) {
            arrayList4.add(ak4.c(2, fj6.M0(2131750641, null), "non_contacts", true));
        }
        if ((this.H & 4) != 0) {
            arrayList4.add(ak4.c(4, fj6.M0(2131750697, null), "groups", true));
        }
        if ((this.H & 8) != 0) {
            arrayList4.add(ak4.c(8, fj6.M0(2131750723, null), "channels", true));
        }
        if ((this.H & 16) != 0) {
            arrayList4.add(ak4.c(16, fj6.M0(2131750724, null), "bots", true));
        }
        int i5 = 5;
        if (!this.J.isEmpty()) {
            if (!this.e && this.J.size() >= 8) {
                size2 = Math.min(5, this.J.size());
            } else {
                size2 = this.J.size();
            }
            int i6 = 0;
            while (true) {
                arrayList2 = this.J;
                if (i6 >= size2) {
                    break;
                }
                int i7 = i5;
                long longValue = ((Long) arrayList2.get(i6)).longValue();
                ?? laVar3 = new la(1, false);
                laVar3.g = true;
                laVar3.h = longValue;
                arrayList4.add(laVar3);
                i6++;
                i5 = i7;
            }
            i = i5;
            if (size2 != arrayList2.size()) {
                ak4 b2 = ak4.b(2131230875, fj6.G(this.J.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b2.c = new View.OnClickListener(this) {
                    public final ik4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b22 = r2;
                        ik4 ik4Var = this.b;
                        switch (b22) {
                            case 0:
                                ik4Var.y0();
                                return;
                            case 1:
                                ik4Var.I0(true);
                                return;
                            case 2:
                                ik4Var.e = true;
                                ik4Var.K0();
                                return;
                            case 3:
                                ik4Var.I0(false);
                                return;
                            case 4:
                                ik4Var.f = true;
                                ik4Var.K0();
                                return;
                            default:
                                sj7 sj7Var = ik4Var.r;
                                if (sj7Var != null && sj7Var.c()) {
                                    js4.X0(ik4Var, sj7Var.a, new jj4(ik4Var, (byte) 0));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ik4Var.getParentActivity());
                                String M032 = fj6.M0(2131750713, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M032;
                                zeVar.X = fj6.M0(2131750712, null);
                                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                alertDialog$Builder.j(fj6.M0(2131751521, null), new gj4(ik4Var, (byte) 2));
                                ik4Var.showDialog(zeVar);
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    ane.X(textView, yle.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                };
                arrayList4.add(b2);
            }
        } else {
            i = 5;
        }
        arrayList4.add(ak4.d(fj6.M0(2131750695, null)));
        sj7 sj7Var = this.r;
        if (!sj7Var.c()) {
            String M04 = fj6.M0(2131750701, null);
            ?? laVar4 = new la(0, false);
            laVar4.d = M04;
            arrayList4.add(laVar4);
            ak4 b3 = ak4.b(2131232036, fj6.M0(2131750638, null), false);
            b3.c = new View.OnClickListener(this) {
                public final ik4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    ik4 ik4Var = this.b;
                    switch (b22) {
                        case 0:
                            ik4Var.y0();
                            return;
                        case 1:
                            ik4Var.I0(true);
                            return;
                        case 2:
                            ik4Var.e = true;
                            ik4Var.K0();
                            return;
                        case 3:
                            ik4Var.I0(false);
                            return;
                        case 4:
                            ik4Var.f = true;
                            ik4Var.K0();
                            return;
                        default:
                            sj7 sj7Var2 = ik4Var.r;
                            if (sj7Var2 != null && sj7Var2.c()) {
                                js4.X0(ik4Var, sj7Var2.a, new jj4(ik4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ik4Var.getParentActivity());
                            String M032 = fj6.M0(2131750713, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M032;
                            zeVar.X = fj6.M0(2131750712, null);
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            alertDialog$Builder.j(fj6.M0(2131751521, null), new gj4(ik4Var, (byte) 2));
                            ik4Var.showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b3);
            int i8 = this.H;
            int i9 = mk7.A5;
            if ((i8 & 32) != 0) {
                arrayList4.add(ak4.c(32, fj6.M0(2131750659, null), "muted", false));
            }
            if ((this.H & 64) != 0) {
                arrayList4.add(ak4.c(64, fj6.M0(2131750640, null), "read", false));
            }
            if ((this.H & 128) != 0) {
                arrayList4.add(ak4.c(128, fj6.M0(2131750727, null), "archived", false));
            }
            if (!this.K.isEmpty()) {
                if (!this.f && this.K.size() >= 8) {
                    size = Math.min(i, this.K.size());
                } else {
                    size = this.K.size();
                }
                int i10 = 0;
                while (true) {
                    arrayList = this.K;
                    if (i10 >= size) {
                        break;
                    }
                    long longValue2 = ((Long) arrayList.get(i10)).longValue();
                    ?? laVar5 = new la(1, false);
                    laVar5.g = false;
                    laVar5.h = longValue2;
                    arrayList4.add(laVar5);
                    i10++;
                }
                if (size != arrayList.size()) {
                    ak4 b4 = ak4.b(2131230875, fj6.G(this.K.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b4.c = new View.OnClickListener(this) {
                        public final ik4 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b22 = r2;
                            ik4 ik4Var = this.b;
                            switch (b22) {
                                case 0:
                                    ik4Var.y0();
                                    return;
                                case 1:
                                    ik4Var.I0(true);
                                    return;
                                case 2:
                                    ik4Var.e = true;
                                    ik4Var.K0();
                                    return;
                                case 3:
                                    ik4Var.I0(false);
                                    return;
                                case 4:
                                    ik4Var.f = true;
                                    ik4Var.K0();
                                    return;
                                default:
                                    sj7 sj7Var2 = ik4Var.r;
                                    if (sj7Var2 != null && sj7Var2.c()) {
                                        js4.X0(ik4Var, sj7Var2.a, new jj4(ik4Var, (byte) 0));
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ik4Var.getParentActivity());
                                    String M032 = fj6.M0(2131750713, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M032;
                                    zeVar.X = fj6.M0(2131750712, null);
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(fj6.M0(2131751521, null), new gj4(ik4Var, (byte) 2));
                                    ik4Var.showDialog(zeVar);
                                    TextView textView = (TextView) zeVar.d(-1);
                                    if (textView != null) {
                                        ane.X(textView, yle.k7, null);
                                        return;
                                    }
                                    return;
                            }
                        }
                    };
                    arrayList4.add(b4);
                }
            }
            arrayList4.add(ak4.d(fj6.M0(2131750700, null)));
        }
        if (getMessagesController().s4 || !getUserConfig().p()) {
            arrayList4.add(new la(9, false));
            arrayList4.add(new la(10, false));
            arrayList4.add(ak4.d(fj6.M0(2131750539, null)));
        }
        ArrayList arrayList5 = this.P;
        if (arrayList5.isEmpty()) {
            String M05 = fj6.M0(2131750626, null);
            ?? laVar6 = new la(0, false);
            laVar6.d = M05;
            laVar6.f = true;
            arrayList4.add(laVar6);
            arrayList4.add(ak4.b(2131232045, fj6.M0(2131750625, null), false));
            arrayList4.add(ak4.d(fj6.M0(2131750666, null)));
        } else {
            String M06 = fj6.M0(2131750668, null);
            ?? laVar7 = new la(0, false);
            laVar7.d = M06;
            laVar7.f = true;
            arrayList4.add(laVar7);
            arrayList4.add(new la(8, false));
            for (int i11 = 0; i11 < arrayList5.size(); i11++) {
                ?? laVar8 = new la(7, false);
                laVar8.m = (TL_chatlists.TL_exportedChatlistInvite) arrayList5.get(i11);
                arrayList4.add(laVar8);
            }
            if (sj7Var.c()) {
                M0 = fj6.M0(2131750666, null);
            } else {
                M0 = fj6.M0(2131750667, null);
            }
            arrayList4.add(ak4.d(M0));
        }
        if (!this.s) {
            ak4 b5 = ak4.b(0, fj6.M0(2131750713, null), true);
            b5.c = new View.OnClickListener(this) {
                public final ik4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    ik4 ik4Var = this.b;
                    switch (b22) {
                        case 0:
                            ik4Var.y0();
                            return;
                        case 1:
                            ik4Var.I0(true);
                            return;
                        case 2:
                            ik4Var.e = true;
                            ik4Var.K0();
                            return;
                        case 3:
                            ik4Var.I0(false);
                            return;
                        case 4:
                            ik4Var.f = true;
                            ik4Var.K0();
                            return;
                        default:
                            sj7 sj7Var2 = ik4Var.r;
                            if (sj7Var2 != null && sj7Var2.c()) {
                                js4.X0(ik4Var, sj7Var2.a, new jj4(ik4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ik4Var.getParentActivity());
                            String M032 = fj6.M0(2131750713, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M032;
                            zeVar.X = fj6.M0(2131750712, null);
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            alertDialog$Builder.j(fj6.M0(2131751521, null), new gj4(ik4Var, (byte) 2));
                            ik4Var.showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b5);
            arrayList4.add(ak4.d(null));
        }
        fk4 fk4Var = this.b;
        if (fk4Var != null) {
            fk4Var.E(arrayList3, arrayList4);
        }
    }

    public final void L0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.a != null) {
                int v0 = yle.v0(null, yle.s6, false);
                int v02 = yle.v0(null, yle.Rl, false);
                if (v0 != this.Z || v02 != this.a0) {
                    this.Z = v0;
                    this.a0 = v02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.a.getChildCount();
                        } else {
                            ov ovVar = this.a;
                            if (i == 1) {
                                attachedScrapChildCount = ovVar.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = ovVar.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = ovVar.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                R = this.a.getChildAt(i2);
                            } else {
                                ov ovVar2 = this.a;
                                if (i == 1) {
                                    R = ovVar2.Z(i2);
                                } else if (i == 2) {
                                    R = ovVar2.S(i2);
                                } else {
                                    R = ovVar2.R(i2);
                                }
                            }
                            if (R instanceof q9f) {
                                q9f q9fVar = (q9f) R;
                                q9fVar.e0 = true;
                                q9fVar.U = v0;
                                q9fVar.V = v02;
                                if (i != 0) {
                                    ((q9f) R).i(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.di));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override
    public final boolean canBeginSlide() {
        return s0(true);
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        boolean z = this.s;
        gva gvaVar = this.simpleActionBar;
        sj7 sj7Var = this.r;
        if (z) {
            gvaVar.setTitle(fj6.M0(2131750651, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = gvaVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(dc7.Q5(oz3.m(sj7Var.b, titleFontMetricsInt, false, null, 0), sj7Var.c, titleFontMetricsInt, false));
            gva gvaVar2 = this.simpleActionBar;
            if (gvaVar2 != null) {
                int i3 = 26;
                if (gvaVar2.getTitleTextView() != null) {
                    bwa titleTextView = this.simpleActionBar.getTitleTextView();
                    if (this.y) {
                        i = 0;
                    } else {
                        i = 26;
                    }
                    titleTextView.setEmojiCacheType(i);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    bwa titleTextView2 = this.simpleActionBar.getTitleTextView2();
                    if (this.y) {
                        i3 = 0;
                    }
                    titleTextView2.setEmojiCacheType(i3);
                }
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 17));
        gva gvaVar3 = this.simpleActionBar;
        if (this.s) {
            i2 = 2131751676;
        } else {
            i2 = 2131745475;
        }
        this.c = gvaVar3.D(1, fj6.M0(i2, null), null, null);
        qa1 qa1Var = new qa1((byte) 2, context, this);
        this.fragmentView = qa1Var;
        ov ovVar = new ov((byte) 17, context, this);
        this.a = ovVar;
        ovVar.z1();
        this.a.setLayoutManager(new xb6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        qa1Var.addView(this.a, euh.c(-1.0f, -1));
        ov ovVar2 = this.a;
        fk4 fk4Var = new fk4(this, context);
        this.b = fk4Var;
        ovVar2.setAdapter(fk4Var);
        this.a.setOnItemClickListener(new t(this, (byte) 28));
        this.a.setOnItemLongClickListener(new gj4(this, (byte) 1));
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.a.setItemAnimator(re3Var);
        this.a.setOnScrollListener(new fq2(this, (byte) 12));
        t0(false);
        if (!this.R && sj7Var != null && sj7Var.c()) {
            this.R = true;
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.chatlist = tLObject;
            tLObject.filter_id = sj7Var.a;
            this.Q = getConnectionsManager().sendRequest(tLMethod, new lj4(this, (byte) 0));
        }
        return this.fragmentView;
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        zb2 zb2Var = new zb2(this, (byte) 4);
        arrayList.add(new cne(this.a, 16, new Class[]{bm5.class, pie.class, q9f.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.j7));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.k6));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"ImageView"}, (Drawable[]) null, (bne) null, yle.H6));
        arrayList.add(new cne(this.a, 0, new Class[]{q9f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, zb2Var, yle.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        bx3 bx3Var;
        dk4 dk4Var = this.O;
        if (dk4Var != null && (bx3Var = dk4Var.b) != null && bx3Var.e) {
            if (z) {
                bx3Var.m(true);
                return false;
            }
            return false;
        }
        return s0(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        K0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.Q != 0) {
            getConnectionsManager().cancelRequest(this.Q, true);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        dk4 dk4Var;
        View view = this.fragmentView;
        if (view != null && (dk4Var = this.O) != null && dk4Var.b.e) {
            view.requestLayout();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        K0();
        ga4 ga4Var = this.X;
        if (ga4Var != null) {
            ga4Var.run();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        bx3 bx3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            L0();
            try {
                dk4 dk4Var = this.O;
                if (dk4Var != null && (bx3Var = dk4Var.b) != null && bx3Var.getEditText() != null && (themedColor = getThemedColor(yle.xi)) != this.Y) {
                    this.Y = themedColor;
                    this.O.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    public final boolean s0(boolean z) {
        if (this.c.x.f) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                boolean z2 = this.s;
                ze zeVar = alertDialog$Builder.a;
                if (z2) {
                    zeVar.V = fj6.M0(2131750706, null);
                    zeVar.X = fj6.M0(2131750708, null);
                    alertDialog$Builder.j(fj6.M0(2131750707, null), new gj4(this, (byte) 0));
                } else {
                    zeVar.V = fj6.M0(2131750705, null);
                    zeVar.X = fj6.M0(2131750709, null);
                    alertDialog$Builder.j(fj6.M0(2131754169, null), new gj4(this, (byte) 3));
                }
                alertDialog$Builder.g(fj6.M0(2131747112, null), new gj4(this, (byte) 4));
                showDialog(zeVar);
            }
            return false;
        }
        return true;
    }

    public final void t0(boolean z) {
        boolean z2;
        boolean z3 = true;
        if (!TextUtils.isEmpty(this.x) && this.x.length() <= 12) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if ((this.H & mk7.B5) == 0 && this.J.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 && !this.s) {
                this.h = false;
                sj7 sj7Var = this.r;
                if (sj7Var.h.size() != this.J.size()) {
                    this.h = true;
                }
                if (sj7Var.i.size() != this.K.size()) {
                    this.h = true;
                }
                if (sj7Var.m != this.I) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(sj7Var.h);
                    Collections.sort(this.J);
                    if (!sj7Var.h.equals(this.J)) {
                        this.h = true;
                    }
                    Collections.sort(sj7Var.i);
                    Collections.sort(this.K);
                    if (!sj7Var.i.equals(this.K)) {
                        this.h = true;
                    }
                }
                if (sj7Var.n == (!this.y) && TextUtils.equals(sj7Var.b, this.x) && sj7Var.g == this.H) {
                    z3 = this.h;
                }
                z2 = z3;
            }
        }
        this.c.a(z2, z);
    }

    public final void u0() {
        String M0;
        if (this.s) {
            if (TextUtils.isEmpty(this.x) || !this.n) {
                int i = this.H;
                int i2 = mk7.B5;
                int i3 = i & i2;
                String str = "";
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = fj6.M0(2131750653, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = fj6.M0(2131750654, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = fj6.M0(2131750714, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = fj6.M0(2131750641, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = fj6.M0(2131750697, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = fj6.M0(2131750724, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = fj6.M0(2131750723, null);
                    }
                    M0 = "";
                }
                if (M0.length() <= 12) {
                    str = M0;
                }
                this.x = str;
                yj4 yj4Var = this.M;
                if (yj4Var != null) {
                    yj4Var.e(nn.cloneSpans(str, -1, yj4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                ci9 N = this.a.N(this.d);
                if (N != null) {
                    this.b.y(N);
                }
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0() {
        gu2 gu2Var;
        mk7 messagesController = getMessagesController();
        sj7 sj7Var = this.r;
        messagesController.D5(sj7Var);
        ArrayList<g8c> arrayList = new ArrayList<>();
        for (int i = 0; i < sj7Var.h.size(); i++) {
            long longValue = ((Long) sj7Var.h.get(i)).longValue();
            if (longValue < 0 && r0(getMessagesController().O0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().n1(longValue));
            }
        }
        if (getUserConfig().p()) {
            gu2Var = getMessagesController().r4.u1;
        } else {
            gu2Var = getMessagesController().r4.t1;
        }
        if (arrayList.size() > gu2Var.f()) {
            showDialog(new kb6(4, this.currentAccount, null, getParentActivity(), this));
        } else if (!arrayList.isEmpty()) {
            dvd dvdVar = new dvd();
            ?? tLObject = new TLObject();
            dvdVar.chatlist = tLObject;
            tLObject.filter_id = sj7Var.a;
            dvdVar.peers = arrayList;
            dvdVar.title = "";
            getConnectionsManager().sendRequest(dvdVar, new lj4(this, (byte) 1));
        } else {
            fj4 fj4Var = new fj4(sj7Var, null);
            fj4Var.y = new jj4(this, (byte) 3);
            fj4Var.x = new jj4(this, (byte) 4);
            presentFragment(fj4Var);
        }
    }

    public final void x0() {
        if (this.w) {
            this.w = false;
            Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
            sj7 sj7Var = this.r;
            Spannable Q5 = dc7.Q5(oz3.m(sj7Var.b, titleFontMetricsInt, false, null, 0), sj7Var.c, titleFontMetricsInt, false);
            gva gvaVar = this.simpleActionBar;
            gvaVar.getClass();
            i63 i63Var = i63.h;
            if (!gvaVar.O()) {
                gvaVar.setTitle(Q5);
                return;
            } else {
                gvaVar.c.f(Q5, true, 220L, i63Var);
                return;
            }
        }
        finishFragment();
    }

    public final void y0() {
        int i;
        int i2;
        this.y = !this.y;
        zj4 zj4Var = this.N;
        if (zj4Var != null) {
            ck ckVar = zj4Var.r;
            String str = null;
            if (v0(this.x)) {
                if (this.y) {
                    i2 = 2131750658;
                } else {
                    i2 = 2131750657;
                }
                str = fj6.M0(i2, null);
            }
            ckVar.setText(str);
        }
        cn.r(this.currentAccount, this.y);
        t0(true);
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            int i3 = 26;
            if (gvaVar.getTitleTextView() != null) {
                bwa titleTextView = this.simpleActionBar.getTitleTextView();
                if (this.y) {
                    i = 0;
                } else {
                    i = 26;
                }
                titleTextView.setEmojiCacheType(i);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                bwa titleTextView2 = this.simpleActionBar.getTitleTextView2();
                if (this.y) {
                    i3 = 0;
                }
                titleTextView2.setEmojiCacheType(i3);
            }
        }
    }

    public final void z0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite != null) {
            int i = 0;
            while (true) {
                arrayList = this.P;
                if (i < arrayList.size()) {
                    if (TextUtils.equals(((TL_chatlists.TL_exportedChatlistInvite) arrayList.get(i)).url, tL_exportedChatlistInvite.url)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                arrayList.remove(i);
                if (arrayList.isEmpty()) {
                    sj7 sj7Var = this.r;
                    int i2 = sj7Var.g;
                    int i3 = mk7.A5;
                    sj7Var.g = i2 & (-513);
                }
                K0();
            }
        }
    }
}
