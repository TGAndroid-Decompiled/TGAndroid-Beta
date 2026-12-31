package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class nla implements ss7 {
    public boolean H;
    public final r7g I;
    public boolean f;
    public boolean h;
    public final kla[] n;
    public final long r;
    public final long s;
    public long w;
    public final e x;
    public int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public int[] b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] e = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final ArrayList y = new ArrayList();

    public nla(e eVar) {
        int i;
        lqb P0;
        this.x = eVar;
        if (eVar instanceof lz1) {
            lz1 lz1Var = (lz1) eVar;
            long a = lz1Var.a();
            this.r = a;
            this.w = lz1Var.R();
            this.s = lz1Var.b();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().J1().f(a, new yjf(this) {
                    public final nla b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        int i2 = 0;
                        nla nlaVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = nlaVar.y;
                                boolean booleanValue = bool.booleanValue();
                                nlaVar.f = booleanValue;
                                nlaVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i2 < size) {
                                        ((ola) arrayList.get(i2)).X();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList2 = nlaVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                nlaVar.f = booleanValue2;
                                nlaVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        ((ola) arrayList2.get(i2)).X();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
        } else if (eVar instanceof ProfileActivity) {
            ProfileActivity profileActivity = (ProfileActivity) eVar;
            if (profileActivity.k1) {
                this.r = profileActivity.getUserConfig().e();
                this.s = profileActivity.a();
            } else {
                long a2 = profileActivity.a();
                this.r = a2;
                this.s = profileActivity.j1;
                lqb lqbVar = profileActivity.y2;
                if (lqbVar != null) {
                    c(lqbVar);
                }
                if (a2 != eVar.getUserConfig().e()) {
                    eVar.getMessagesController().J1().f(a2, new yjf(this) {
                        public final nla b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            int i2 = 0;
                            nla nlaVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b) {
                                case 0:
                                    ArrayList arrayList = nlaVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    nlaVar.f = booleanValue;
                                    nlaVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i2 < size) {
                                            ((ola) arrayList.get(i2)).X();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ArrayList arrayList2 = nlaVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    nlaVar.f = booleanValue2;
                                    nlaVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            ((ola) arrayList2.get(i2)).X();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                }
            }
        } else if (eVar instanceof jq6) {
            this.r = ((jq6) eVar).e;
        } else if (eVar instanceof jl3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && nth.y(this.r) && (P0 = eVar.getMessagesController().P0(-this.r)) != null) {
            long j = P0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new kla[9];
        int i2 = 0;
        while (true) {
            kla[] klaVarArr = this.n;
            if (i2 >= klaVarArr.length) {
                break;
            }
            klaVarArr[i2] = new kla();
            kla klaVar = this.n[i2];
            if (nth.B(this.r)) {
                i = Integer.MIN_VALUE;
            } else {
                i = Integer.MAX_VALUE;
            }
            klaVar.j[0] = i;
            this.n[i2].j[1] = Integer.MAX_VALUE;
            i2++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.I = null;
            return;
        }
        ws7 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        r7g r7gVar = new r7g(notificationCenter, this);
        r7gVar.b(ws7.Z);
        r7gVar.b(ws7.Y);
        r7gVar.b(1);
        r7gVar.b(ws7.J);
        r7gVar.b(ws7.X);
        r7gVar.b(ws7.v);
        r7gVar.b(ws7.o0);
        r7gVar.b(ws7.V);
        r7gVar.b(ws7.a2);
        r7gVar.b(ws7.G5);
        r7gVar.b(ws7.m3);
        this.I = r7gVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            cw6 mediaDataController = eVar.getMediaDataController();
            long j = this.s;
            mediaDataController.h0(this.r, eVar.getClassGuid(), j);
            if (this.w != 0) {
                eVar.getMediaDataController().h0(this.w, eVar.getClassGuid(), this.s);
            }
        }
    }

    public final void b(e eVar) {
        if (eVar == this.x) {
            this.y.clear();
            r7g r7gVar = this.I;
            if (r7gVar != null) {
                r7gVar.a();
            }
        }
    }

    public final void c(lqb lqbVar) {
        e eVar = this.x;
        if (eVar != null && lqbVar != null) {
            long j = lqbVar.migrated_from_chat_id;
            if (j != 0 && this.w == 0) {
                this.w = -j;
                eVar.getMediaDataController().h0(this.w, eVar.getClassGuid(), this.s);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r27, int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nla.didReceivedNotification(int, int, java.lang.Object[]):void");
    }
}
