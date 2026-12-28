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
public final class hk4 extends e {
    public int H;
    public int I;
    public ArrayList J;
    public ArrayList K;
    public final LongSparseIntArray L;
    public xj4 M;
    public yj4 N;
    public ck4 O;
    public final ArrayList P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final ArrayList T;
    public float U;
    public ym5 V;
    public boolean W;
    public fa4 X;
    public int Y;
    public int Z;
    public ov a;
    public int a0;
    public ek4 b;
    public pta c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final ni7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public hk4(ni7 ni7Var, ArrayList arrayList) {
        super(null);
        ni7 ni7Var2;
        this.d = -1;
        this.y = true;
        this.P = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = -5.0f;
        this.r = ni7Var;
        if (ni7Var == null) {
            ni7 ni7Var3 = new ni7();
            this.r = ni7Var3;
            ni7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().O0.get(this.r.a);
                ni7Var2 = this.r;
                if (obj == null) {
                    break;
                }
                ni7Var2.a++;
            }
            ni7Var2.b = "";
            ni7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(nm.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = nz3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = xa7.P5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        cn.r(this.currentAccount, z);
        ni7 ni7Var4 = this.r;
        this.H = ni7Var4.g;
        this.I = ni7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.J = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.K = new ArrayList(this.r.i);
        this.L = this.r.j.clone();
    }

    public static void D0(ni7 ni7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (ni7Var.g != i || z4) {
            ni7Var.e = -1;
            if (z5) {
                ni7Var.d = -1;
            }
        }
        ni7Var.g = i;
        ni7Var.b = str;
        ni7Var.c = arrayList;
        ni7Var.m = i2;
        ni7Var.i = arrayList3;
        ni7Var.h = arrayList2;
        ni7Var.n = z;
        if (z2) {
            gj7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.u4;
            ArrayList arrayList4 = messagesController.L0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = 254;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((ni7) messagesController.L0.get(i4)).f);
                }
                ni7Var.f = i3 - 1;
                boolean d = ((ni7) messagesController.L0.get(0)).d();
                ArrayList arrayList5 = messagesController.L0;
                if (d) {
                    arrayList5.add(1, ni7Var);
                } else {
                    arrayList5.add(0, ni7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((ni7) messagesController.L0.get(i6)).f);
                }
                ni7Var.f = i5 + 1;
                messagesController.L0.add(ni7Var);
            }
            messagesController.O0.put(ni7Var.a, ni7Var);
            int i7 = ni7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.R4();
            }
            if (hashSet.contains(0)) {
                messagesController.o5(null);
            }
            if (messagesController.L0.size() == 1 && fna.m(messagesController.currentAccount) != 5) {
                fna.n1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", fna.n1).apply();
            }
            messagesController.v3();
        } else {
            eVar.getMessagesController().M3(ni7Var);
        }
        xl7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.b(new dy6(messagesStorage, ni7Var, z3, (byte) 5));
        if (z3) {
            g4e g4eVar = new g4e();
            ArrayList V0 = eVar.getMessagesController().V0();
            int size3 = V0.size();
            for (int i8 = 0; i8 < size3; i8 = ss6.g(((ni7) V0.get(i8)).a, i8, 1, g4eVar.order)) {
            }
            eVar.getConnectionsManager().sendRequest(g4eVar, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void F0(TLRPC.TL_error tL_error, e eVar, u41 u41Var) {
        if (tL_error != null && !TextUtils.isEmpty(tL_error.text)) {
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                new gb6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
                emb.w(null, 2131750571, u41Var, null);
            } else if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                emb.w(null, 2131750570, u41Var, null);
            } else if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                new gb6(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                new gb6(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                new gb6(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
                emb.w(null, 2131747778, u41Var, null);
            } else if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
                new gb6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
                new gb6(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else {
                emb.w(null, 2131743328, u41Var, null);
            }
        }
    }

    public static void H0(final ni7 ni7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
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
        tLMethod.id = ni7Var.a;
        zxb zxbVar = new zxb();
        tLMethod.filter = zxbVar;
        int i5 = gj7.A5;
        zxbVar.contacts = (i & 1) != 0;
        zxbVar.non_contacts = (i & 2) != 0;
        zxbVar.groups = (i & 4) != 0;
        zxbVar.broadcasts = (i & 8) != 0;
        zxbVar.bots = (i & 16) != 0;
        zxbVar.exclude_muted = (i & 32) != 0;
        zxbVar.exclude_read = (i & 64) != 0;
        zxbVar.exclude_archived = (i & 128) != 0;
        zxbVar.id = ni7Var.a;
        zxbVar.title = new TLRPC.TL_textWithEntities();
        zxb zxbVar2 = tLMethod.filter;
        TLRPC.TL_textWithEntities tL_textWithEntities = zxbVar2.title;
        tL_textWithEntities.text = str;
        tL_textWithEntities.entities = arrayList;
        zxbVar2.title_noanimate = z;
        int i6 = zxbVar2.flags;
        if (i2 < 0) {
            zxbVar2.flags = i6 & (-134217729);
            zxbVar2.color = 0;
        } else {
            zxbVar2.flags = i6 | 134217728;
            zxbVar2.color = i2;
        }
        gj7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!fj3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new gj4(longSparseIntArray, (byte) 0));
        }
        int i8 = 0;
        while (i8 < i3) {
            zxb zxbVar3 = tLMethod.filter;
            if (i8 == 0) {
                arrayList4 = zxbVar3.include_peers;
                arrayList5 = arrayList2;
            } else if (i8 == 1) {
                arrayList4 = zxbVar3.exclude_peers;
                arrayList5 = arrayList3;
            } else {
                arrayList4 = zxbVar3.pinned_peers;
                arrayList5 = arrayList6;
            }
            int size2 = arrayList5.size();
            while (i4 < size2) {
                ArrayList arrayList7 = arrayList5;
                Long l = (Long) arrayList7.get(i4);
                ze zeVar3 = zeVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !fj3.B(longValue)) {
                    if (longValue > 0) {
                        qzc b2 = messagesController.b2(l);
                        if (b2 != null) {
                            ?? tLObject = new TLObject();
                            tLObject.user_id = longValue;
                            tLObject.access_hash = b2.access_hash;
                            arrayList4.add(tLObject);
                        }
                    } else {
                        long j = -longValue;
                        tub O0 = messagesController.O0(Long.valueOf(j));
                        if (O0 != null) {
                            if (pe2.T(O0)) {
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
                final ni7 ni7Var2 = ni7Var;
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
                                    tg4.g(e, true);
                                }
                            }
                            hk4.D0(ni7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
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
        D0(ni7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public static CharSequence M0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            SharedPreferences g1 = gj7.g1();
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
                    int v0 = aje.v0(null, aje.Ci, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(v0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(aje.v0(null, aje.Bi, false), mode));
                    vo2 vo2Var = new vo2(e2, e3);
                    vo2Var.setBounds(0, 0, vo2Var.getIntrinsicWidth(), vo2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(vo2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static boolean r0(tub tubVar) {
        if (!pe2.y(3, tubVar)) {
            if (!pe2.t0(tubVar) || tubVar.join_request) {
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
        ni7 ni7Var;
        if (!this.W && (ni7Var = this.r) != null && ni7Var.c() && ni7Var.e()) {
            this.W = true;
            this.X = new fa4(this, z, i, (byte) 1);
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
        ym5 ym5Var = this.V;
        if (ym5Var != null) {
            ym5Var.f(true);
            this.V = null;
        }
        G0(new jj4(this, (byte) 0), true);
    }

    public final void G0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        H0(this.r, this.H, charSequenceArr[0].toString(), getMediaDataController().Z(charSequenceArr, false, true), !this.y, this.I, this.J, this.K, this.L, this.s, false, this.h, true, z, this, new mj4(this, runnable, (byte) 1));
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
        usersSelectActivity.n = new j61(this, z, (byte) 6);
        presentFragment(usersSelectActivity);
    }

    public final void J0(zj4 zj4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        ze zeVar = alertDialog$Builder.a;
        if (z) {
            zeVar.V = ki6.M0(2131750630, null);
            if (obj instanceof String) {
                zeVar.X = ki6.a0(null, null, 2131750631, charSequence);
            } else if (obj instanceof qzc) {
                zeVar.X = ki6.a0(null, null, 2131750629, charSequence);
            } else {
                zeVar.X = ki6.a0(null, null, 2131750632, charSequence);
            }
        } else {
            zeVar.V = ki6.M0(2131750635, null);
            if (obj instanceof String) {
                zeVar.X = ki6.a0(null, null, 2131750636, charSequence);
            } else if (obj instanceof qzc) {
                zeVar.X = ki6.a0(null, null, 2131750634, charSequence);
            } else {
                zeVar.X = ki6.a0(null, null, 2131750637, charSequence);
            }
        }
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.j(ki6.M0(2131744308, null), new ii(this, zj4Var, z, (byte) 8));
        showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            cke.X(textView, aje.k7, null);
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
        String M02 = ki6.M0(2131750656, null);
        if (v0(this.x)) {
            if (this.y) {
                i2 = 2131750658;
            } else {
                i2 = 2131750657;
            }
            str = ki6.M0(i2, null);
        } else {
            str = null;
        }
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final hk4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hk4 hk4Var = this.b;
                switch (b) {
                    case 0:
                        hk4Var.y0();
                        return;
                    case 1:
                        hk4Var.I0(true);
                        return;
                    case 2:
                        hk4Var.e = true;
                        hk4Var.K0();
                        return;
                    case 3:
                        hk4Var.I0(false);
                        return;
                    case 4:
                        hk4Var.f = true;
                        hk4Var.K0();
                        return;
                    default:
                        ni7 ni7Var = hk4Var.r;
                        if (ni7Var != null && ni7Var.c()) {
                            is4.X0(hk4Var, ni7Var.a, new ij4(hk4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hk4Var.getParentActivity());
                        String M03 = ki6.M0(2131750713, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M03;
                        zeVar.X = ki6.M0(2131750712, null);
                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                        alertDialog$Builder.j(ki6.M0(2131751521, null), new fj4(hk4Var, (byte) 2));
                        hk4Var.showDialog(zeVar);
                        TextView textView = (TextView) zeVar.d(-1);
                        if (textView != null) {
                            cke.X(textView, aje.k7, null);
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
        arrayList4.add(zj4.d(null));
        String M03 = ki6.M0(2131750696, null);
        ?? laVar2 = new la(0, false);
        laVar2.d = M03;
        arrayList4.add(laVar2);
        zj4 b = zj4.b(2131232036, ki6.M0(2131750736, null), false);
        b.c = new View.OnClickListener(this) {
            public final hk4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                hk4 hk4Var = this.b;
                switch (b2) {
                    case 0:
                        hk4Var.y0();
                        return;
                    case 1:
                        hk4Var.I0(true);
                        return;
                    case 2:
                        hk4Var.e = true;
                        hk4Var.K0();
                        return;
                    case 3:
                        hk4Var.I0(false);
                        return;
                    case 4:
                        hk4Var.f = true;
                        hk4Var.K0();
                        return;
                    default:
                        ni7 ni7Var = hk4Var.r;
                        if (ni7Var != null && ni7Var.c()) {
                            is4.X0(hk4Var, ni7Var.a, new ij4(hk4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hk4Var.getParentActivity());
                        String M032 = ki6.M0(2131750713, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M032;
                        zeVar.X = ki6.M0(2131750712, null);
                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                        alertDialog$Builder.j(ki6.M0(2131751521, null), new fj4(hk4Var, (byte) 2));
                        hk4Var.showDialog(zeVar);
                        TextView textView = (TextView) zeVar.d(-1);
                        if (textView != null) {
                            cke.X(textView, aje.k7, null);
                            return;
                        }
                        return;
                }
            }
        };
        arrayList4.add(b);
        int i3 = this.H;
        int i4 = gj7.A5;
        if ((i3 & 1) != 0) {
            arrayList4.add(zj4.c(1, ki6.M0(2131750714, null), "contacts", true));
        }
        if ((this.H & 2) != 0) {
            arrayList4.add(zj4.c(2, ki6.M0(2131750641, null), "non_contacts", true));
        }
        if ((this.H & 4) != 0) {
            arrayList4.add(zj4.c(4, ki6.M0(2131750697, null), "groups", true));
        }
        if ((this.H & 8) != 0) {
            arrayList4.add(zj4.c(8, ki6.M0(2131750723, null), "channels", true));
        }
        if ((this.H & 16) != 0) {
            arrayList4.add(zj4.c(16, ki6.M0(2131750724, null), "bots", true));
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
                zj4 b2 = zj4.b(2131230875, ki6.G(this.J.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b2.c = new View.OnClickListener(this) {
                    public final hk4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b22 = r2;
                        hk4 hk4Var = this.b;
                        switch (b22) {
                            case 0:
                                hk4Var.y0();
                                return;
                            case 1:
                                hk4Var.I0(true);
                                return;
                            case 2:
                                hk4Var.e = true;
                                hk4Var.K0();
                                return;
                            case 3:
                                hk4Var.I0(false);
                                return;
                            case 4:
                                hk4Var.f = true;
                                hk4Var.K0();
                                return;
                            default:
                                ni7 ni7Var = hk4Var.r;
                                if (ni7Var != null && ni7Var.c()) {
                                    is4.X0(hk4Var, ni7Var.a, new ij4(hk4Var, (byte) 0));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hk4Var.getParentActivity());
                                String M032 = ki6.M0(2131750713, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M032;
                                zeVar.X = ki6.M0(2131750712, null);
                                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                alertDialog$Builder.j(ki6.M0(2131751521, null), new fj4(hk4Var, (byte) 2));
                                hk4Var.showDialog(zeVar);
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    cke.X(textView, aje.k7, null);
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
        arrayList4.add(zj4.d(ki6.M0(2131750695, null)));
        ni7 ni7Var = this.r;
        if (!ni7Var.c()) {
            String M04 = ki6.M0(2131750701, null);
            ?? laVar4 = new la(0, false);
            laVar4.d = M04;
            arrayList4.add(laVar4);
            zj4 b3 = zj4.b(2131232036, ki6.M0(2131750638, null), false);
            b3.c = new View.OnClickListener(this) {
                public final hk4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    hk4 hk4Var = this.b;
                    switch (b22) {
                        case 0:
                            hk4Var.y0();
                            return;
                        case 1:
                            hk4Var.I0(true);
                            return;
                        case 2:
                            hk4Var.e = true;
                            hk4Var.K0();
                            return;
                        case 3:
                            hk4Var.I0(false);
                            return;
                        case 4:
                            hk4Var.f = true;
                            hk4Var.K0();
                            return;
                        default:
                            ni7 ni7Var2 = hk4Var.r;
                            if (ni7Var2 != null && ni7Var2.c()) {
                                is4.X0(hk4Var, ni7Var2.a, new ij4(hk4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hk4Var.getParentActivity());
                            String M032 = ki6.M0(2131750713, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M032;
                            zeVar.X = ki6.M0(2131750712, null);
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder.j(ki6.M0(2131751521, null), new fj4(hk4Var, (byte) 2));
                            hk4Var.showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b3);
            int i8 = this.H;
            int i9 = gj7.A5;
            if ((i8 & 32) != 0) {
                arrayList4.add(zj4.c(32, ki6.M0(2131750659, null), "muted", false));
            }
            if ((this.H & 64) != 0) {
                arrayList4.add(zj4.c(64, ki6.M0(2131750640, null), "read", false));
            }
            if ((this.H & 128) != 0) {
                arrayList4.add(zj4.c(128, ki6.M0(2131750727, null), "archived", false));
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
                    zj4 b4 = zj4.b(2131230875, ki6.G(this.K.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b4.c = new View.OnClickListener(this) {
                        public final hk4 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b22 = r2;
                            hk4 hk4Var = this.b;
                            switch (b22) {
                                case 0:
                                    hk4Var.y0();
                                    return;
                                case 1:
                                    hk4Var.I0(true);
                                    return;
                                case 2:
                                    hk4Var.e = true;
                                    hk4Var.K0();
                                    return;
                                case 3:
                                    hk4Var.I0(false);
                                    return;
                                case 4:
                                    hk4Var.f = true;
                                    hk4Var.K0();
                                    return;
                                default:
                                    ni7 ni7Var2 = hk4Var.r;
                                    if (ni7Var2 != null && ni7Var2.c()) {
                                        is4.X0(hk4Var, ni7Var2.a, new ij4(hk4Var, (byte) 0));
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hk4Var.getParentActivity());
                                    String M032 = ki6.M0(2131750713, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M032;
                                    zeVar.X = ki6.M0(2131750712, null);
                                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(ki6.M0(2131751521, null), new fj4(hk4Var, (byte) 2));
                                    hk4Var.showDialog(zeVar);
                                    TextView textView = (TextView) zeVar.d(-1);
                                    if (textView != null) {
                                        cke.X(textView, aje.k7, null);
                                        return;
                                    }
                                    return;
                            }
                        }
                    };
                    arrayList4.add(b4);
                }
            }
            arrayList4.add(zj4.d(ki6.M0(2131750700, null)));
        }
        if (getMessagesController().s4 || !getUserConfig().p()) {
            arrayList4.add(new la(9, false));
            arrayList4.add(new la(10, false));
            arrayList4.add(zj4.d(ki6.M0(2131750539, null)));
        }
        ArrayList arrayList5 = this.P;
        if (arrayList5.isEmpty()) {
            String M05 = ki6.M0(2131750626, null);
            ?? laVar6 = new la(0, false);
            laVar6.d = M05;
            laVar6.f = true;
            arrayList4.add(laVar6);
            arrayList4.add(zj4.b(2131232045, ki6.M0(2131750625, null), false));
            arrayList4.add(zj4.d(ki6.M0(2131750666, null)));
        } else {
            String M06 = ki6.M0(2131750668, null);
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
            if (ni7Var.c()) {
                M0 = ki6.M0(2131750666, null);
            } else {
                M0 = ki6.M0(2131750667, null);
            }
            arrayList4.add(zj4.d(M0));
        }
        if (!this.s) {
            zj4 b5 = zj4.b(0, ki6.M0(2131750713, null), true);
            b5.c = new View.OnClickListener(this) {
                public final hk4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    hk4 hk4Var = this.b;
                    switch (b22) {
                        case 0:
                            hk4Var.y0();
                            return;
                        case 1:
                            hk4Var.I0(true);
                            return;
                        case 2:
                            hk4Var.e = true;
                            hk4Var.K0();
                            return;
                        case 3:
                            hk4Var.I0(false);
                            return;
                        case 4:
                            hk4Var.f = true;
                            hk4Var.K0();
                            return;
                        default:
                            ni7 ni7Var2 = hk4Var.r;
                            if (ni7Var2 != null && ni7Var2.c()) {
                                is4.X0(hk4Var, ni7Var2.a, new ij4(hk4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hk4Var.getParentActivity());
                            String M032 = ki6.M0(2131750713, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M032;
                            zeVar.X = ki6.M0(2131750712, null);
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder.j(ki6.M0(2131751521, null), new fj4(hk4Var, (byte) 2));
                            hk4Var.showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b5);
            arrayList4.add(zj4.d(null));
        }
        ek4 ek4Var = this.b;
        if (ek4Var != null) {
            ek4Var.E(arrayList3, arrayList4);
        }
    }

    public final void L0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.a != null) {
                int v0 = aje.v0(null, aje.s6, false);
                int v02 = aje.v0(null, aje.Rl, false);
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
                            if (R instanceof y5f) {
                                y5f y5fVar = (y5f) R;
                                y5fVar.e0 = true;
                                y5fVar.U = v0;
                                y5fVar.V = v02;
                                if (i != 0) {
                                    ((y5f) R).i(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.g6));
        hashSet.add(Integer.valueOf(aje.di));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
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
        mta mtaVar = this.simpleActionBar;
        ni7 ni7Var = this.r;
        if (z) {
            mtaVar.setTitle(ki6.M0(2131750651, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = mtaVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(xa7.P5(nz3.m(ni7Var.b, titleFontMetricsInt, false, null, 0), ni7Var.c, titleFontMetricsInt, false));
            mta mtaVar2 = this.simpleActionBar;
            if (mtaVar2 != null) {
                int i3 = 26;
                if (mtaVar2.getTitleTextView() != null) {
                    hua titleTextView = this.simpleActionBar.getTitleTextView();
                    if (this.y) {
                        i = 0;
                    } else {
                        i = 26;
                    }
                    titleTextView.setEmojiCacheType(i);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    hua titleTextView2 = this.simpleActionBar.getTitleTextView2();
                    if (this.y) {
                        i3 = 0;
                    }
                    titleTextView2.setEmojiCacheType(i3);
                }
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 17));
        mta mtaVar3 = this.simpleActionBar;
        if (this.s) {
            i2 = 2131751676;
        } else {
            i2 = 2131745508;
        }
        this.c = mtaVar3.D(1, ki6.M0(i2, null), null, null);
        pa1 pa1Var = new pa1((byte) 2, context, this);
        this.fragmentView = pa1Var;
        ov ovVar = new ov((byte) 17, context, this);
        this.a = ovVar;
        ovVar.z1();
        this.a.setLayoutManager(new tb6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        pa1Var.addView(this.a, nqh.c(-1.0f, -1));
        ov ovVar2 = this.a;
        ek4 ek4Var = new ek4(this, context);
        this.b = ek4Var;
        ovVar2.setAdapter(ek4Var);
        this.a.setOnItemClickListener(new t(this, (byte) 28));
        this.a.setOnItemLongClickListener(new fj4(this, (byte) 1));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        this.a.setItemAnimator(qe3Var);
        this.a.setOnScrollListener(new eq2(this, (byte) 12));
        t0(false);
        if (!this.R && ni7Var != null && ni7Var.c()) {
            this.R = true;
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.chatlist = tLObject;
            tLObject.filter_id = ni7Var.a;
            this.Q = getConnectionsManager().sendRequest(tLMethod, new kj4(this, (byte) 0));
        }
        return this.fragmentView;
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        yb2 yb2Var = new yb2(this, (byte) 4);
        arrayList.add(new eke(this.a, 16, new Class[]{zl5.class, tfe.class, y5f.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        arrayList.add(new eke(this.a, 262144, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.j7));
        arrayList.add(new eke(this.a, 262144, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.k6));
        arrayList.add(new eke(this.a, 262144, new Class[]{tfe.class}, new String[]{"ImageView"}, (Drawable[]) null, (dke) null, aje.H6));
        arrayList.add(new eke(this.a, 0, new Class[]{y5f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, yb2Var, aje.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        ax3 ax3Var;
        ck4 ck4Var = this.O;
        if (ck4Var != null && (ax3Var = ck4Var.b) != null && ax3Var.e) {
            if (z) {
                ax3Var.m(true);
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
        ck4 ck4Var;
        View view = this.fragmentView;
        if (view != null && (ck4Var = this.O) != null && ck4Var.b.e) {
            view.requestLayout();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        K0();
        fa4 fa4Var = this.X;
        if (fa4Var != null) {
            fa4Var.run();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        ax3 ax3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            L0();
            try {
                ck4 ck4Var = this.O;
                if (ck4Var != null && (ax3Var = ck4Var.b) != null && ax3Var.getEditText() != null && (themedColor = getThemedColor(aje.xi)) != this.Y) {
                    this.Y = themedColor;
                    this.O.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    public final boolean s0(boolean z) {
        if (this.c.x.f) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                boolean z2 = this.s;
                ze zeVar = alertDialog$Builder.a;
                if (z2) {
                    zeVar.V = ki6.M0(2131750706, null);
                    zeVar.X = ki6.M0(2131750708, null);
                    alertDialog$Builder.j(ki6.M0(2131750707, null), new fj4(this, (byte) 0));
                } else {
                    zeVar.V = ki6.M0(2131750705, null);
                    zeVar.X = ki6.M0(2131750709, null);
                    alertDialog$Builder.j(ki6.M0(2131754169, null), new fj4(this, (byte) 3));
                }
                alertDialog$Builder.g(ki6.M0(2131747145, null), new fj4(this, (byte) 4));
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
            if ((this.H & gj7.B5) == 0 && this.J.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 && !this.s) {
                this.h = false;
                ni7 ni7Var = this.r;
                if (ni7Var.h.size() != this.J.size()) {
                    this.h = true;
                }
                if (ni7Var.i.size() != this.K.size()) {
                    this.h = true;
                }
                if (ni7Var.m != this.I) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(ni7Var.h);
                    Collections.sort(this.J);
                    if (!ni7Var.h.equals(this.J)) {
                        this.h = true;
                    }
                    Collections.sort(ni7Var.i);
                    Collections.sort(this.K);
                    if (!ni7Var.i.equals(this.K)) {
                        this.h = true;
                    }
                }
                if (ni7Var.n == (!this.y) && TextUtils.equals(ni7Var.b, this.x) && ni7Var.g == this.H) {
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
                int i2 = gj7.B5;
                int i3 = i & i2;
                String str = "";
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = ki6.M0(2131750653, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = ki6.M0(2131750654, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = ki6.M0(2131750714, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = ki6.M0(2131750641, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = ki6.M0(2131750697, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = ki6.M0(2131750724, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = ki6.M0(2131750723, null);
                    }
                    M0 = "";
                }
                if (M0.length() <= 12) {
                    str = M0;
                }
                this.x = str;
                xj4 xj4Var = this.M;
                if (xj4Var != null) {
                    xj4Var.e(nn.cloneSpans(str, -1, xj4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                kg9 N = this.a.N(this.d);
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
        fu2 fu2Var;
        gj7 messagesController = getMessagesController();
        ni7 ni7Var = this.r;
        messagesController.F5(ni7Var);
        ArrayList<p5c> arrayList = new ArrayList<>();
        for (int i = 0; i < ni7Var.h.size(); i++) {
            long longValue = ((Long) ni7Var.h.get(i)).longValue();
            if (longValue < 0 && r0(getMessagesController().O0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().n1(longValue));
            }
        }
        if (getUserConfig().p()) {
            fu2Var = getMessagesController().r4.s1;
        } else {
            fu2Var = getMessagesController().r4.r1;
        }
        if (arrayList.size() > fu2Var.f()) {
            showDialog(new gb6(4, this.currentAccount, null, getParentActivity(), this));
        } else if (!arrayList.isEmpty()) {
            isd isdVar = new isd();
            ?? tLObject = new TLObject();
            isdVar.chatlist = tLObject;
            tLObject.filter_id = ni7Var.a;
            isdVar.peers = arrayList;
            isdVar.title = "";
            getConnectionsManager().sendRequest(isdVar, new kj4(this, (byte) 1));
        } else {
            ej4 ej4Var = new ej4(ni7Var, null);
            ej4Var.y = new ij4(this, (byte) 3);
            ej4Var.x = new ij4(this, (byte) 4);
            presentFragment(ej4Var);
        }
    }

    public final void x0() {
        if (this.w) {
            this.w = false;
            Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
            ni7 ni7Var = this.r;
            Spannable P5 = xa7.P5(nz3.m(ni7Var.b, titleFontMetricsInt, false, null, 0), ni7Var.c, titleFontMetricsInt, false);
            mta mtaVar = this.simpleActionBar;
            mtaVar.getClass();
            h63 h63Var = h63.h;
            if (!mtaVar.O()) {
                mtaVar.setTitle(P5);
                return;
            } else {
                mtaVar.c.f(P5, true, 220L, h63Var);
                return;
            }
        }
        finishFragment();
    }

    public final void y0() {
        int i;
        int i2;
        this.y = !this.y;
        yj4 yj4Var = this.N;
        if (yj4Var != null) {
            ck ckVar = yj4Var.r;
            String str = null;
            if (v0(this.x)) {
                if (this.y) {
                    i2 = 2131750658;
                } else {
                    i2 = 2131750657;
                }
                str = ki6.M0(i2, null);
            }
            ckVar.setText(str);
        }
        cn.r(this.currentAccount, this.y);
        t0(true);
        mta mtaVar = this.simpleActionBar;
        if (mtaVar != null) {
            int i3 = 26;
            if (mtaVar.getTitleTextView() != null) {
                hua titleTextView = this.simpleActionBar.getTitleTextView();
                if (this.y) {
                    i = 0;
                } else {
                    i = 26;
                }
                titleTextView.setEmojiCacheType(i);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                hua titleTextView2 = this.simpleActionBar.getTitleTextView2();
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
                    ni7 ni7Var = this.r;
                    int i2 = ni7Var.g;
                    int i3 = gj7.A5;
                    ni7Var.g = i2 & (-513);
                }
                K0();
            }
        }
    }
}
