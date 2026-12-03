package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class efb implements View.OnClickListener {
    public final byte a;
    public final mfb b;

    public efb(mfb mfbVar, byte b) {
        this.a = b;
        this.b = mfbVar;
    }

    @Override
    public final void onClick(View view) {
        pfb pfbVar;
        byte b = this.a;
        mfb mfbVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = mfbVar.d;
                zl6 zl6Var = mfbVar.b;
                ArrayList arrayList = mfbVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    zl6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        zl6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                mfbVar.a0.z1.clear();
                mfbVar.y.d.a();
                mfbVar.g(true);
                mfbVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = mfbVar.d;
                ArrayList arrayList3 = mfbVar.c;
                rfb rfbVar = mfbVar.a0;
                a61 a61Var = mfbVar.w;
                if (!a61Var.R) {
                    int i3 = rfb.T1;
                    int i4 = rfbVar.a;
                    HashMap hashMap3 = rfbVar.k1;
                    ArrayList arrayList4 = rfbVar.j1;
                    HashMap hashMap4 = rfbVar.o1;
                    ArrayList arrayList5 = rfbVar.n1;
                    yg7 s1 = yg7.s1(i4);
                    int i5 = mfbVar.a;
                    if (i5 == 5) {
                        dfb dfbVar = rfbVar.L1;
                        if (dfbVar != null) {
                            dfbVar.a(arrayList3);
                        }
                        rfbVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        TLRPC.TL_editCloseFriends tL_editCloseFriends = new TLRPC.TL_editCloseFriends();
                        tL_editCloseFriends.id.addAll(arrayList3);
                        a61Var.setLoading(true);
                        ConnectionsManager.getInstance(rfbVar.a).sendRequest(tL_editCloseFriends, new yxa(mfbVar, s1, (byte) 11));
                        return;
                    } else if (i5 == 0) {
                        int i6 = rfbVar.D1;
                        if (i6 == 3) {
                            pfbVar = new pfb(rfbVar.D1, rfbVar.a, new ArrayList(rfb.H0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = pfbVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = pfbVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            pfbVar = new pfb(i6, rfbVar.a, rfbVar.m1);
                        } else if (i6 == 4) {
                            pfbVar = new pfb(rfbVar.D1, rfbVar.a, new ArrayList(rfb.H0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = pfbVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = pfbVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            pfbVar = new pfb(i6, rfbVar.a, (ArrayList) null);
                        }
                        rfbVar.B0(pfbVar, new za8(rfbVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (rfbVar.P1) {
                            rfbVar.A0();
                            rfbVar.B0(new pfb(2, rfbVar.a, arrayList3), new za8(rfbVar, (byte) 1), false);
                            return;
                        }
                        rfbVar.A0();
                        rfbVar.h1.D(0);
                        return;
                    } else if (i5 == 3) {
                        if (rfbVar.P1) {
                            HashSet H0 = rfb.H0(arrayList3, hashMap2);
                            if (!H0.isEmpty()) {
                                rfbVar.A0();
                                pfb pfbVar2 = new pfb(3, rfbVar.a, new ArrayList(H0));
                                ArrayList arrayList8 = pfbVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = pfbVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                rfbVar.B0(pfbVar2, new cfb(mfbVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!rfb.H0(arrayList3, hashMap2).isEmpty()) {
                            rfbVar.D1 = 3;
                            rfbVar.A0();
                            rfbVar.h1.D(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet H02 = rfb.H0(arrayList3, hashMap2);
                        a61Var.setLoading(true);
                        wbb O1 = yg7.s1(rfbVar.a).O1();
                        cfb cfbVar = new cfb(mfbVar, (byte) 2);
                        int i7 = O1.a;
                        TLRPC.TL_contacts_setBlocked tL_contacts_setBlocked = new TLRPC.TL_contacts_setBlocked();
                        tL_contacts_setBlocked.my_stories_from = true;
                        HashSet hashSet = O1.L;
                        tL_contacts_setBlocked.limit = hashSet.size();
                        int size3 = O1.N - hashSet.size();
                        O1.N = size3;
                        if (size3 < 0) {
                            O1.N = 0;
                        }
                        hashSet.clear();
                        Iterator it = H02.iterator();
                        while (it.hasNext()) {
                            Long l = (Long) it.next();
                            TLRPC.InputPeer j1 = yg7.s1(i7).j1(l.longValue());
                            if (!(j1 instanceof TLRPC.TL_inputPeerEmpty)) {
                                hashSet.add(l);
                                tL_contacts_setBlocked.id.add(j1);
                            }
                        }
                        O1.N = hashSet.size() + O1.N;
                        tL_contacts_setBlocked.limit = Math.max(tL_contacts_setBlocked.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tL_contacts_setBlocked, new hv9(cfbVar, (byte) 9));
                        return;
                    } else {
                        rfbVar.D1 = i5;
                        rfbVar.A0();
                        rfbVar.h1.D(0);
                        return;
                    }
                }
                return;
            default:
                rfb rfbVar2 = mfbVar.a0;
                if (rfbVar2.E1) {
                    rfbVar2.C1 = 5;
                    rfbVar2.h1.D(1);
                    return;
                }
                rfb rfbVar3 = new rfb(mfbVar.getContext(), rfbVar2.H0);
                rfbVar3.L1 = new dfb(mfbVar, (byte) 1);
                rfbVar3.G1 = rfbVar2.G1;
                rfbVar3.show();
                return;
        }
    }
}
