package defpackage;

import android.graphics.Point;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class a27 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public a27(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        yda ydaVar;
        boolean z;
        byte b = this.a;
        int i = 8;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ResultReceiver resultReceiver = (ResultReceiver) obj;
                try {
                    ydaVar = (yda) ((lr5) obj2).a;
                    a7i.l(ydaVar, "SessionResult must not be null");
                } catch (InterruptedException e) {
                    e = e;
                    log.h("MediaSessionLegacyStub", "Custom command failed", e);
                    ydaVar = new yda(-1);
                } catch (CancellationException e2) {
                    log.h("MediaSessionLegacyStub", "Custom command cancelled", e2);
                    ydaVar = new yda(1);
                } catch (ExecutionException e3) {
                    e = e3;
                    log.h("MediaSessionLegacyStub", "Custom command failed", e);
                    ydaVar = new yda(-1);
                }
                resultReceiver.send(ydaVar.a, ydaVar.b);
                return;
            case 1:
                ((zt2) obj2).accept((o37) obj);
                return;
            case 2:
                n7 n7Var = (n7) obj;
                ((oz1) obj2).r0(true);
                n7Var.requestFocus();
                pm.h3(new rw5(n7Var, (byte) 3));
                return;
            case 3:
                i47 i47Var = (i47) obj2;
                h47 h47Var = (h47) obj;
                int i2 = i47Var.k;
                e eVar = i47Var.g;
                csb importer = h47Var.getImporter();
                i47Var.r = importer;
                LongSparseArray longSparseArray = i47Var.d;
                s8d s8dVar = (s8d) longSparseArray.get(importer.user_id);
                if (s8dVar != null) {
                    eVar.getMessagesController().n4(s8dVar, false, false);
                    Point point = pm.q;
                    if (point.x > point.y) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (s8dVar.photo != null && !z) {
                        if (i47Var.s == null) {
                            r47 r47Var = new r47(i47Var, eVar.getParentActivity(), (rb9) h47Var.getParent(), eVar.getResourceProvider(), i47Var.a);
                            i47Var.s = r47Var;
                            csb csbVar = i47Var.r;
                            wf0 avatarImageView = h47Var.getAvatarImageView();
                            r47Var.r = csbVar;
                            r47Var.w = avatarImageView;
                            s8d b2 = gg7.w1(i2).b2(Long.valueOf(csbVar.user_id));
                            tq5 m = tq5.m(i2, 0, b2);
                            tq5 m2 = tq5.m(i2, 1, b2);
                            if (gg7.w1(i2).c2(csbVar.user_id) == null) {
                                gg7.w1(i2).r3(0, b2, false);
                            }
                            ey8 ey8Var = r47Var.h;
                            ey8Var.setParentAvatarImage(avatarImageView);
                            ey8Var.M(csbVar.user_id, true);
                            ey8Var.H(null, m, m2, true);
                            r47Var.d.setText(iif.r((s8d) longSparseArray.get(csbVar.user_id)));
                            String str = csbVar.about;
                            TextView textView = r47Var.e;
                            textView.setText(str);
                            if (!TextUtils.isEmpty(csbVar.about)) {
                                i = 0;
                            }
                            textView.setVisibility(i);
                            r47Var.H.requestLayout();
                            i47Var.s.setOnDismissListener(new n1(i47Var, (byte) 27));
                            i47Var.s.show();
                            return;
                        }
                        return;
                    }
                    i47Var.b = true;
                    eVar.dismissCurrentDialog();
                    Bundle bundle = new Bundle();
                    ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                    bundle.putLong("user_id", s8dVar.id);
                    bundle.putBoolean("removeFragmentOnChatOpen", false);
                    eVar.presentFragment(profileActivity);
                    return;
                }
                return;
            case 4:
                z77 z77Var = (z77) obj2;
                z77Var.n = (TLRPC.Document) obj;
                ws7.f(z77Var.K1).k(119, z77Var);
                return;
            case 5:
                da7 da7Var = (da7) obj2;
                jzc jzcVar = (jzc) obj;
                if (da7Var.getParentActivity() != null) {
                    Toast.makeText(da7Var.getParentActivity(), jzcVar.error, 1).show();
                    return;
                }
                return;
            case 6:
                gg7 gg7Var = (gg7) obj2;
                utd utdVar = (utd) obj;
                gg7Var.n1.clear();
                gg7Var.u1.clear();
                gg7Var.o4(utdVar.users, false);
                gg7Var.h4(utdVar.chats, false);
                return;
            case 7:
                gg7 gg7Var2 = (gg7) obj2;
                v4d v4dVar = (v4d) obj;
                long[] h2 = gg7Var2.getMessagesStorage().h2(v4dVar.random_id, 0L, null, v4dVar.id, 0, -1, 0);
                if (h2 != null) {
                    pm.h3(new dk6(gg7Var2, h2, v4dVar, (byte) 24));
                    return;
                }
                return;
            case 8:
                c7d c7dVar = (c7d) obj;
                ((gg7) obj2).getNotificationCenter().k(78, 2, c7dVar.message, c7dVar.type);
                return;
            case 9:
                m4d m4dVar = (m4d) obj;
                ((gg7) obj2).getNotificationCenter().k(179, Long.valueOf(m4dVar.call.id), m4dVar, Boolean.FALSE);
                return;
            case 10:
                j3d j3dVar = (j3d) obj;
                ((gg7) obj2).getNotificationCenter().k(179, Long.valueOf(j3dVar.call.id), j3dVar, Boolean.FALSE);
                return;
            case 11:
                x7d x7dVar = (x7d) obj;
                ((gg7) obj2).getNotificationCenter().k(306, Long.valueOf(x7dVar.user_id), x7dVar.action);
                return;
            case 12:
                d3d d3dVar = (d3d) obj;
                ((gg7) obj2).getNotificationCenter().k(306, Long.valueOf(-d3dVar.chat_id), d3dVar.action);
                return;
            case 13:
                gg7 gg7Var3 = (gg7) obj2;
                qtd qtdVar = (qtd) obj;
                gg7Var3.o4(qtdVar.users, false);
                gg7Var3.h4(qtdVar.chats, false);
                return;
            case 14:
                jkd jkdVar = (jkd) obj;
                ((gg7) obj2).q(jkdVar.pending_suggestions, jkdVar.dismissed_suggestions, jkdVar.custom_pending_suggestion);
                return;
            case 15:
                ((gg7) obj2).Y2((ijd) obj);
                return;
            case 16:
                ((gg7) obj2).getNotificationCenter().k(78, 4, ((qkd) obj).terms_of_service);
                return;
            case 17:
                gg7 gg7Var4 = (gg7) obj2;
                u65 u65Var = (u65) obj;
                if (u65Var != null) {
                    u65Var.run();
                }
                gg7Var4.getNotificationCenter().k(2, 2);
                gg7Var4.getNotificationCenter().k(42, new Object[0]);
                return;
            case 18:
                gg7 gg7Var5 = (gg7) obj2;
                gg7Var5.getClass();
                gg7Var5.L0(((m2d) obj).channel_id, 1, 0L, null);
                return;
            case 19:
                gg7 gg7Var6 = (gg7) obj2;
                ghd ghdVar = (ghd) obj;
                gg7Var6.o4(ghdVar.users, false);
                gg7Var6.h4(ghdVar.chats, false);
                return;
            case 20:
                z77 z77Var2 = (z77) obj;
                long E0 = z77.E0(z77Var2.k);
                int j1 = z77Var2.j1();
                bm6 bm6Var = ((gg7) obj2).F0;
                ArrayList arrayList = (ArrayList) bm6Var.f(E0);
                if (arrayList == null) {
                    arrayList = zo6.s(bm6Var, E0);
                }
                if (!arrayList.contains(Integer.valueOf(j1))) {
                    arrayList.add(Integer.valueOf(j1));
                    return;
                }
                return;
            case 21:
                yjf yjfVar = (yjf) obj2;
                Runnable runnable = (Runnable) obj;
                if (yjfVar != null) {
                    yjfVar.a(null);
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 22:
                gg7 gg7Var7 = (gg7) obj2;
                khd khdVar = (khd) obj;
                gg7Var7.o4(khdVar.users, false);
                gg7Var7.h4(khdVar.chats, false);
                return;
            case 23:
                gg7 gg7Var8 = (gg7) obj2;
                g8d g8dVar = (g8d) obj;
                gg7Var8.o4(g8dVar.users, false);
                gg7Var8.h4(g8dVar.chats, false);
                ArrayList<iqb> arrayList2 = g8dVar.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    gg7Var8.getNotificationCenter().k(31, Long.valueOf(g8dVar.chats.get(0).id));
                    return;
                } else {
                    gg7Var8.getNotificationCenter().k(32, new Object[0]);
                    return;
                }
            case 24:
                gg7 gg7Var9 = (gg7) obj2;
                zod zodVar = (zod) obj;
                gg7Var9.getClass();
                gg7Var9.o4(zodVar.users, false);
                gg7Var9.h4(zodVar.chats, false);
                return;
            case 25:
                gg7 gg7Var10 = (gg7) obj2;
                ((i87) obj).a(gg7Var10.V4);
                gg7Var10.U4 = false;
                return;
            case 26:
                au2 au2Var = (au2) obj2;
                s8d s8dVar2 = (s8d) obj;
                if (au2Var != null) {
                    au2Var.accept(s8dVar2);
                    return;
                }
                return;
            case 27:
                y82 y82Var = (y82) obj2;
                jxb jxbVar = (jxb) obj;
                if (y82Var != null) {
                    y82Var.a(jxbVar);
                    return;
                }
                return;
            case 28:
                ((xo2) obj2).a(0, (jxb) obj);
                return;
            default:
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                connectionsManager.sendRequest((ewd) obj, new zg5(connectionsManager, (byte) 8));
                return;
        }
    }
}
