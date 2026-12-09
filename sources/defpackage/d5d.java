package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class d5d implements vd, vl3 {
    public final e5d a;

    public d5d(e5d e5dVar) {
        this.a = e5dVar;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final void m(de deVar, int i) {
        xta xtaVar;
        xta xtaVar2;
        int i2;
        String str;
        e5d e5dVar = this.a;
        WallpapersListActivity wallpapersListActivity = e5dVar.a;
        Activity parentActivity = wallpapersListActivity.getParentActivity();
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        de deVar2 = new de(3, null, parentActivity);
        wallpapersListActivity.M = deVar2;
        deVar2.j0 = false;
        deVar2.show();
        int[] iArr = {0};
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            Object valueAt = longSparseArray.valueAt(i3);
            if (valueAt instanceof g5d) {
                g5d g5dVar = (g5d) valueAt;
                TLRPC.WallPaper wallPaper = g5dVar.k;
                if (wallPaper != null && wallPaper.id < 0) {
                    ml7 messagesStorage = wallpapersListActivity.getMessagesStorage();
                    messagesStorage.a.b(new nk7(messagesStorage, g5dVar.k.id, (byte) 3));
                    wallpapersListActivity.c0.remove(g5dVar);
                    wallpapersListActivity.a0.remove(g5dVar.a());
                } else {
                    valueAt = wallPaper;
                }
            }
            if (valueAt instanceof TLRPC.WallPaper) {
                iArr[0] = iArr[0] + 1;
                TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) valueAt;
                TL_account.saveWallPaper savewallpaper = new TL_account.saveWallPaper();
                savewallpaper.settings = new TLRPC.TL_wallPaperSettings();
                savewallpaper.unsave = true;
                if (valueAt instanceof TLRPC.TL_wallPaperNoFile) {
                    TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                    tL_inputWallPaperNoFile.id = wallPaper2.id;
                    savewallpaper.wallpaper = tL_inputWallPaperNoFile;
                } else {
                    TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
                    tL_inputWallPaper.id = wallPaper2.id;
                    tL_inputWallPaper.access_hash = wallPaper2.access_hash;
                    savewallpaper.wallpaper = tL_inputWallPaper;
                }
                String str2 = wallPaper2.slug;
                if (str2 != null && str2.equals(wallpapersListActivity.P)) {
                    if (nwb.g1()) {
                        str = "t";
                    } else {
                        str = "d";
                    }
                    wallpapersListActivity.P = str;
                    nwb.I.v(null);
                    nwb.u1(true);
                }
                i2 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(savewallpaper, new u0b(e5dVar, iArr, (byte) 28));
            }
        }
        if (iArr[0] == 0) {
            wallpapersListActivity.E0(true);
        }
        longSparseArray.clear();
        xtaVar = ((e) wallpapersListActivity).simpleActionBar;
        xtaVar.L();
        xtaVar2 = ((e) wallpapersListActivity).simpleActionBar;
        xtaVar2.x(true);
    }

    @Override
    public final boolean r(bm3 bm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f8c f8cVar) {
        xta xtaVar;
        xta xtaVar2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        String b;
        WallpapersListActivity wallpapersListActivity = this.a.a;
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < longSparseArray.size(); i9++) {
            Object valueAt = longSparseArray.valueAt(i9);
            if (valueAt instanceof TLRPC.TL_wallPaper) {
                Typeface typeface = bm.a;
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) valueAt;
                b = "https://" + xi7.s1(njc.t0).P2 + "/bg/" + tL_wallPaper.slug;
                StringBuilder sb2 = new StringBuilder();
                TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
                if (wallPaperSettings != null) {
                    if (wallPaperSettings.blur) {
                        sb2.append("blur");
                    }
                    if (tL_wallPaper.settings.motion) {
                        if (sb2.length() > 0) {
                            sb2.append("+");
                        }
                        sb2.append("motion");
                    }
                }
                if (sb2.length() > 0) {
                    StringBuilder l = k10.l(b, "?mode=");
                    l.append(sb2.toString());
                    b = l.toString();
                }
            } else if (valueAt instanceof g5d) {
                b = ((g5d) valueAt).b();
            }
            if (!TextUtils.isEmpty(b)) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(b);
            }
        }
        longSparseArray.clear();
        xtaVar = ((e) wallpapersListActivity).simpleActionBar;
        xtaVar.L();
        xtaVar2 = ((e) wallpapersListActivity).simpleActionBar;
        xtaVar2.x(true);
        if (arrayList.size() <= 1) {
            long j = ((ll7) arrayList.get(0)).a;
            i5 = ((e) wallpapersListActivity).currentAccount;
            if (j != njc.h(i5).e() && charSequence == null) {
                long j2 = ((ll7) arrayList.get(0)).a;
                Bundle k = lu2.k("scrollToTopOnResume", true);
                if (gi3.B(j2)) {
                    k.putInt("enc_id", (int) (4294967295L & j2));
                } else {
                    if (gi3.D(j2)) {
                        k.putLong("user_id", j2);
                    } else if (gi3.y(j2)) {
                        k.putLong("chat_id", -j2);
                    }
                    i6 = ((e) wallpapersListActivity).currentAccount;
                    if (!xi7.s1(i6).C(k, bm3Var, null, null)) {
                        return true;
                    }
                }
                i7 = ((e) wallpapersListActivity).currentAccount;
                dv7.f(i7).k(dv7.s, new Object[0]);
                wallpapersListActivity.presentFragment(new kw1(k), true);
                i8 = ((e) wallpapersListActivity).currentAccount;
                qfa.B(i8).q0(ofa.b(sb.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                return true;
            }
        }
        wallpapersListActivity.I0();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            long j3 = ((ll7) arrayList.get(i10)).a;
            if (charSequence != null) {
                i4 = ((e) wallpapersListActivity).currentAccount;
                qfa.B(i4).q0(ofa.b(charSequence.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            if (!TextUtils.isEmpty(sb)) {
                i3 = ((e) wallpapersListActivity).currentAccount;
                qfa.B(i3).q0(ofa.b(sb.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
        }
        bm3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean u(bm3 bm3Var) {
        return false;
    }
}
