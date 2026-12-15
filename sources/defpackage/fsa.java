package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class fsa implements kv7 {
    public boolean E;
    public final f9d F;
    public boolean f;
    public boolean h;
    public final csa[] n;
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

    public fsa(e eVar) {
        int i;
        TLRPC.ChatFull N0;
        this.x = eVar;
        if (eVar instanceof r02) {
            r02 r02Var = (r02) eVar;
            long a = r02Var.a();
            this.r = a;
            this.w = r02Var.N();
            this.s = r02Var.c();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().F1().f(a, new qmc(this) {
                    public final fsa b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        int i2 = 0;
                        fsa fsaVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = fsaVar.y;
                                boolean booleanValue = bool.booleanValue();
                                fsaVar.f = booleanValue;
                                fsaVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i2 < size) {
                                        ((gsa) arrayList.get(i2)).R();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList2 = fsaVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                fsaVar.f = booleanValue2;
                                fsaVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        ((gsa) arrayList2.get(i2)).R();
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
                    eVar.getMessagesController().F1().f(a2, new qmc(this) {
                        public final fsa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            int i2 = 0;
                            fsa fsaVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b) {
                                case 0:
                                    ArrayList arrayList = fsaVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    fsaVar.f = booleanValue;
                                    fsaVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i2 < size) {
                                            ((gsa) arrayList.get(i2)).R();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ArrayList arrayList2 = fsaVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    fsaVar.f = booleanValue2;
                                    fsaVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            ((gsa) arrayList2.get(i2)).R();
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
        } else if (eVar instanceof us6) {
            this.r = ((us6) eVar).e;
        } else if (eVar instanceof nm3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && ri3.y(this.r) && (N0 = eVar.getMessagesController().N0(-this.r)) != null) {
            long j = N0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new csa[9];
        int i2 = 0;
        while (true) {
            csa[] csaVarArr = this.n;
            if (i2 >= csaVarArr.length) {
                break;
            }
            csaVarArr[i2] = new csa();
            csa csaVar = this.n[i2];
            if (ri3.B(this.r)) {
                i = Integer.MIN_VALUE;
            } else {
                i = Integer.MAX_VALUE;
            }
            csaVar.j[0] = i;
            this.n[i2].j[1] = Integer.MAX_VALUE;
            i2++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.F = null;
            return;
        }
        ov7 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        f9d f9dVar = new f9d(notificationCenter, this);
        f9dVar.b(ov7.Z);
        f9dVar.b(ov7.Y);
        f9dVar.b(1);
        f9dVar.b(ov7.J);
        f9dVar.b(ov7.X);
        f9dVar.b(ov7.v);
        f9dVar.b(ov7.o0);
        f9dVar.b(ov7.V);
        f9dVar.b(ov7.a2);
        f9dVar.b(ov7.C5);
        f9dVar.b(ov7.j3);
        this.F = f9dVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            my6 mediaDataController = eVar.getMediaDataController();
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
            f9d f9dVar = this.F;
            if (f9dVar != null) {
                f9dVar.a();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fsa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }
}
