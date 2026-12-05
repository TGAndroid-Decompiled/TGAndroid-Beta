package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class tpa implements nt7 {
    public boolean E;
    public final ofa F;
    public boolean f;
    public boolean h;
    public final qpa[] n;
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

    public tpa(e eVar) {
        int i;
        TLRPC.ChatFull N0;
        this.x = eVar;
        if (eVar instanceof l02) {
            l02 l02Var = (l02) eVar;
            long a = l02Var.a();
            this.r = a;
            this.w = l02Var.N();
            this.s = l02Var.c();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().F1().f(a, new fkc(this) {
                    public final tpa b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        int i2 = 0;
                        tpa tpaVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = tpaVar.y;
                                boolean booleanValue = bool.booleanValue();
                                tpaVar.f = booleanValue;
                                tpaVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i2 < size) {
                                        ((upa) arrayList.get(i2)).R();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList2 = tpaVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                tpaVar.f = booleanValue2;
                                tpaVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        ((upa) arrayList2.get(i2)).R();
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
                    eVar.getMessagesController().F1().f(a2, new fkc(this) {
                        public final tpa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            int i2 = 0;
                            tpa tpaVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b) {
                                case 0:
                                    ArrayList arrayList = tpaVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    tpaVar.f = booleanValue;
                                    tpaVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i2 < size) {
                                            ((upa) arrayList.get(i2)).R();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ArrayList arrayList2 = tpaVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    tpaVar.f = booleanValue2;
                                    tpaVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            ((upa) arrayList2.get(i2)).R();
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
        } else if (eVar instanceof pq6) {
            this.r = ((pq6) eVar).e;
        } else if (eVar instanceof rl3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && uh3.y(this.r) && (N0 = eVar.getMessagesController().N0(-this.r)) != null) {
            long j = N0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new qpa[9];
        int i2 = 0;
        while (true) {
            qpa[] qpaVarArr = this.n;
            if (i2 >= qpaVarArr.length) {
                break;
            }
            qpaVarArr[i2] = new qpa();
            qpa qpaVar = this.n[i2];
            if (uh3.B(this.r)) {
                i = Integer.MIN_VALUE;
            } else {
                i = Integer.MAX_VALUE;
            }
            qpaVar.j[0] = i;
            this.n[i2].j[1] = Integer.MAX_VALUE;
            i2++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.F = null;
            return;
        }
        rt7 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        ofa ofaVar = new ofa(notificationCenter, this);
        ofaVar.b(rt7.Z);
        ofaVar.b(rt7.Y);
        ofaVar.b(1);
        ofaVar.b(rt7.J);
        ofaVar.b(rt7.X);
        ofaVar.b(rt7.v);
        ofaVar.b(rt7.o0);
        ofaVar.b(rt7.V);
        ofaVar.b(rt7.a2);
        ofaVar.b(rt7.C5);
        ofaVar.b(rt7.j3);
        this.F = ofaVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            sw6 mediaDataController = eVar.getMediaDataController();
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
            ofa ofaVar = this.F;
            if (ofaVar != null) {
                ofaVar.a();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tpa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }
}
