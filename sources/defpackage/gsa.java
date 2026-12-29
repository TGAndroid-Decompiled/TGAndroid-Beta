package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class gsa implements ax7 {
    public boolean H;
    public final zia I;
    public boolean f;
    public boolean h;
    public final dsa[] n;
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

    public gsa(e eVar) {
        int i;
        dxb P0;
        this.x = eVar;
        if (eVar instanceof p02) {
            p02 p02Var = (p02) eVar;
            long a = p02Var.a();
            this.r = a;
            this.w = p02Var.S();
            this.s = p02Var.b();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().J1().f(a, new ubf(this) {
                    public final gsa b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        int i2 = 0;
                        gsa gsaVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = gsaVar.y;
                                boolean booleanValue = bool.booleanValue();
                                gsaVar.f = booleanValue;
                                gsaVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i2 < size) {
                                        ((hsa) arrayList.get(i2)).Y();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList2 = gsaVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                gsaVar.f = booleanValue2;
                                gsaVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        ((hsa) arrayList2.get(i2)).Y();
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
                dxb dxbVar = profileActivity.y2;
                if (dxbVar != null) {
                    c(dxbVar);
                }
                if (a2 != eVar.getUserConfig().e()) {
                    eVar.getMessagesController().J1().f(a2, new ubf(this) {
                        public final gsa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            int i2 = 0;
                            gsa gsaVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b) {
                                case 0:
                                    ArrayList arrayList = gsaVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    gsaVar.f = booleanValue;
                                    gsaVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i2 < size) {
                                            ((hsa) arrayList.get(i2)).Y();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ArrayList arrayList2 = gsaVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    gsaVar.f = booleanValue2;
                                    gsaVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            ((hsa) arrayList2.get(i2)).Y();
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
        } else if (eVar instanceof gu6) {
            this.r = ((gu6) eVar).e;
        } else if (eVar instanceof an3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && gj3.y(this.r) && (P0 = eVar.getMessagesController().P0(-this.r)) != null) {
            long j = P0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new dsa[9];
        int i2 = 0;
        while (true) {
            dsa[] dsaVarArr = this.n;
            if (i2 >= dsaVarArr.length) {
                break;
            }
            dsaVarArr[i2] = new dsa();
            dsa dsaVar = this.n[i2];
            if (gj3.B(this.r)) {
                i = Integer.MIN_VALUE;
            } else {
                i = Integer.MAX_VALUE;
            }
            dsaVar.j[0] = i;
            this.n[i2].j[1] = Integer.MAX_VALUE;
            i2++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.I = null;
            return;
        }
        ex7 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        zia ziaVar = new zia(notificationCenter, this);
        ziaVar.b(ex7.Z);
        ziaVar.b(ex7.Y);
        ziaVar.b(1);
        ziaVar.b(ex7.J);
        ziaVar.b(ex7.X);
        ziaVar.b(ex7.v);
        ziaVar.b(ex7.o0);
        ziaVar.b(ex7.V);
        ziaVar.b(ex7.a2);
        ziaVar.b(ex7.G5);
        ziaVar.b(ex7.m3);
        this.I = ziaVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            zz6 mediaDataController = eVar.getMediaDataController();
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
            zia ziaVar = this.I;
            if (ziaVar != null) {
                ziaVar.a();
            }
        }
    }

    public final void c(dxb dxbVar) {
        e eVar = this.x;
        if (eVar != null && dxbVar != null) {
            long j = dxbVar.migrated_from_chat_id;
            if (j != 0 && this.w == 0) {
                this.w = -j;
                eVar.getMediaDataController().h0(this.w, eVar.getClassGuid(), this.s);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r27, int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gsa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }
}
