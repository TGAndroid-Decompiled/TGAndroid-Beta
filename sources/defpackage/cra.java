package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class cra implements zu7 {
    public boolean E;
    public final t7d F;
    public boolean f;
    public boolean h;
    public final zqa[] n;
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

    public cra(e eVar) {
        int i;
        TLRPC.ChatFull N0;
        this.x = eVar;
        if (eVar instanceof u02) {
            u02 u02Var = (u02) eVar;
            long a = u02Var.a();
            this.r = a;
            this.w = u02Var.N();
            this.s = u02Var.c();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().F1().f(a, new glc(this) {
                    public final cra b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        int i2 = 0;
                        cra craVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = craVar.y;
                                boolean booleanValue = bool.booleanValue();
                                craVar.f = booleanValue;
                                craVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i2 < size) {
                                        ((dra) arrayList.get(i2)).R();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList2 = craVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                craVar.f = booleanValue2;
                                craVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        ((dra) arrayList2.get(i2)).R();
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
                    eVar.getMessagesController().F1().f(a2, new glc(this) {
                        public final cra b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            int i2 = 0;
                            cra craVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b) {
                                case 0:
                                    ArrayList arrayList = craVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    craVar.f = booleanValue;
                                    craVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i2 < size) {
                                            ((dra) arrayList.get(i2)).R();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ArrayList arrayList2 = craVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    craVar.f = booleanValue2;
                                    craVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            ((dra) arrayList2.get(i2)).R();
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
        } else if (eVar instanceof as6) {
            this.r = ((as6) eVar).e;
        } else if (eVar instanceof bm3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && gi3.y(this.r) && (N0 = eVar.getMessagesController().N0(-this.r)) != null) {
            long j = N0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new zqa[9];
        int i2 = 0;
        while (true) {
            zqa[] zqaVarArr = this.n;
            if (i2 >= zqaVarArr.length) {
                break;
            }
            zqaVarArr[i2] = new zqa();
            zqa zqaVar = this.n[i2];
            if (gi3.B(this.r)) {
                i = Integer.MIN_VALUE;
            } else {
                i = Integer.MAX_VALUE;
            }
            zqaVar.j[0] = i;
            this.n[i2].j[1] = Integer.MAX_VALUE;
            i2++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.F = null;
            return;
        }
        dv7 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        t7d t7dVar = new t7d(notificationCenter, this);
        t7dVar.b(dv7.Z);
        t7dVar.b(dv7.Y);
        t7dVar.b(1);
        t7dVar.b(dv7.J);
        t7dVar.b(dv7.X);
        t7dVar.b(dv7.v);
        t7dVar.b(dv7.o0);
        t7dVar.b(dv7.V);
        t7dVar.b(dv7.a2);
        t7dVar.b(dv7.C5);
        t7dVar.b(dv7.j3);
        this.F = t7dVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            dy6 mediaDataController = eVar.getMediaDataController();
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
            t7d t7dVar = this.F;
            if (t7dVar != null) {
                t7dVar.a();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cra.didReceivedNotification(int, int, java.lang.Object[]):void");
    }
}
