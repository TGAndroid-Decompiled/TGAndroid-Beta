package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class kla implements ap7 {
    public boolean E;
    public final hba F;
    public boolean f;
    public boolean h;
    public final hla[] n;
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

    public kla(e eVar) {
        int i;
        TLRPC.ChatFull N0;
        this.x = eVar;
        if (eVar instanceof nz1) {
            nz1 nz1Var = (nz1) eVar;
            long a = nz1Var.a();
            this.r = a;
            this.w = nz1Var.L();
            this.s = nz1Var.c();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().F1().f(a, new gfc(this) {
                    public final kla b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        int i2 = 0;
                        kla klaVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = klaVar.y;
                                boolean booleanValue = bool.booleanValue();
                                klaVar.f = booleanValue;
                                klaVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i2 < size) {
                                        ((lla) arrayList.get(i2)).P();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList2 = klaVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                klaVar.f = booleanValue2;
                                klaVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        ((lla) arrayList2.get(i2)).P();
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
            if (profileActivity.h1) {
                this.r = profileActivity.getUserConfig().e();
                this.s = profileActivity.a();
            } else {
                long a2 = profileActivity.a();
                this.r = a2;
                this.s = profileActivity.g1;
                TLRPC.ChatFull chatFull = profileActivity.v2;
                if (chatFull != null) {
                    c(chatFull);
                }
                if (a2 != eVar.getUserConfig().e()) {
                    eVar.getMessagesController().F1().f(a2, new gfc(this) {
                        public final kla b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            int i2 = 0;
                            kla klaVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b) {
                                case 0:
                                    ArrayList arrayList = klaVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    klaVar.f = booleanValue;
                                    klaVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i2 < size) {
                                            ((lla) arrayList.get(i2)).P();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ArrayList arrayList2 = klaVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    klaVar.f = booleanValue2;
                                    klaVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            ((lla) arrayList2.get(i2)).P();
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
        } else if (eVar instanceof jn6) {
            this.r = ((jn6) eVar).e;
        } else if (eVar instanceof dk3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && fg3.y(this.r) && (N0 = eVar.getMessagesController().N0(-this.r)) != null) {
            long j = N0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new hla[9];
        int i2 = 0;
        while (true) {
            hla[] hlaVarArr = this.n;
            if (i2 >= hlaVarArr.length) {
                break;
            }
            hlaVarArr[i2] = new hla();
            hla hlaVar = this.n[i2];
            if (fg3.B(this.r)) {
                i = Integer.MIN_VALUE;
            } else {
                i = Integer.MAX_VALUE;
            }
            hlaVar.j[0] = i;
            this.n[i2].j[1] = Integer.MAX_VALUE;
            i2++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.F = null;
            return;
        }
        ep7 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        hba hbaVar = new hba(notificationCenter, this);
        hbaVar.b(ep7.X);
        hbaVar.b(ep7.W);
        hbaVar.b(1);
        hbaVar.b(ep7.J);
        hbaVar.b(ep7.V);
        hbaVar.b(ep7.v);
        hbaVar.b(ep7.m0);
        hbaVar.b(ep7.T);
        hbaVar.b(ep7.Y1);
        hbaVar.b(ep7.A5);
        hbaVar.b(ep7.i3);
        this.F = hbaVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            ot6 mediaDataController = eVar.getMediaDataController();
            long j = this.s;
            mediaDataController.g0(this.r, eVar.getClassGuid(), j);
            if (this.w != 0) {
                eVar.getMediaDataController().g0(this.w, eVar.getClassGuid(), this.s);
            }
        }
    }

    public final void b(e eVar) {
        if (eVar == this.x) {
            this.y.clear();
            hba hbaVar = this.F;
            if (hbaVar != null) {
                hbaVar.a();
            }
        }
    }

    public final void c(TLRPC.ChatFull chatFull) {
        e eVar = this.x;
        if (eVar != null && chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.w == 0) {
                this.w = -j;
                eVar.getMediaDataController().g0(this.w, eVar.getClassGuid(), this.s);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r27, int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kla.didReceivedNotification(int, int, java.lang.Object[]):void");
    }
}
