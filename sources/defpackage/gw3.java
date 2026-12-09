package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.ui.o;
public final class gw3 implements ActionMode.Callback {
    public final byte a;
    public Object b;
    public final Object c;

    public gw3(bvb bvbVar) {
        this.a = (byte) 1;
        this.c = bvbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        kh6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((bvb) this.c).k0 != null && ((String) this.b) != null && !am9.c0().contains((String) this.b)) {
            z = true;
        } else {
            z = false;
        }
        findItem.setVisible(z);
    }

    @Override
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        pa7 pa7Var;
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((jw3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                bvb bvbVar = (bvb) obj;
                psb psbVar = bvbVar.m0;
                if (bvbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (bvbVar.w() && bvbVar.a()) {
                            if (!bvbVar.B()) {
                                CharSequence q = bvbVar.q();
                                if (q != null) {
                                    bm.g(q);
                                }
                            }
                            bvbVar.t();
                            bvbVar.e(true);
                            q9f q9fVar = bvbVar.D;
                            if (q9fVar != null) {
                                q9fVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!bvbVar.I() && (r = bvbVar.r(bvbVar.W, false)) != null) {
                            bvbVar.u = 0;
                            bvbVar.v = r.length();
                            bvbVar.t();
                            bvbVar.v();
                            bm.r(psbVar);
                            bm.f3(psbVar);
                        }
                    } else if (itemId == 3) {
                        if (bvbVar.k0 != null) {
                            String language = kh6.D0().y.getLanguage();
                            vt vtVar = bvbVar.k0;
                            CharSequence q2 = bvbVar.q();
                            psb psbVar2 = new psb(this, (byte) 3);
                            o oVar = vtVar.a;
                            dcc.M0(oVar.M, oVar.N, (String) this.b, language, q2, null, psbVar2);
                        }
                        bvbVar.t();
                    } else if (itemId == 2131296504) {
                        if (bvbVar.w()) {
                            wub wubVar = bvbVar.W;
                            if (wubVar instanceof vd2) {
                                pa7Var = ((vd2) wubVar).getMessageObject();
                            } else {
                                pa7Var = null;
                            }
                            if (pa7Var != null && bvbVar.q() != null) {
                                bvbVar.H(bvbVar.u, bvbVar.v, pa7Var);
                                bvbVar.e(true);
                            }
                        }
                        bvbVar.t();
                    } else if (itemId == 16908320) {
                        bvbVar.C();
                        bvbVar.t();
                    } else if (itemId == 16908322) {
                        bvbVar.G();
                        bvbVar.t();
                    } else {
                        bvbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((jw3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, 16908321, 0, 17039361);
                menu.add(0, 2131296504, 1, kh6.M0(2131746106, null));
                menu.add(0, 3, 2, kh6.M0(2131743544, null));
                menu.add(0, 16908320, 3, 17039363);
                menu.add(0, 16908322, 4, 17039371);
                menu.add(0, 16908319, 5, 17039373);
                return true;
        }
    }

    @Override
    public final void onDestroyActionMode(ActionMode actionMode) {
        switch (this.a) {
            case 0:
                ((jw3) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        bvb bvbVar;
        wub wubVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(2131296504);
                if (findItem != null) {
                    findItem.setVisible(((bvb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(16908321);
                if (findItem2 != null) {
                    findItem2.setVisible(((bvb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(16908319);
                if (findItem3 != null && (wubVar = (bvbVar = (bvb) this.c).W) != null) {
                    CharSequence r = bvbVar.r(wubVar, false);
                    if (!((bvb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((bvb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        bvb bvbVar2 = (bvb) this.c;
                        if (!bvbVar2.Z && (bvbVar2.u > 0 || bvbVar2.v < r.length() - 1)) {
                            findItem3.setVisible(true);
                        } else {
                            findItem3.setVisible(false);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(16908320);
                if (findItem4 != null) {
                    findItem4.setVisible(((bvb) this.c) instanceof xp9);
                }
                MenuItem findItem5 = menu.findItem(16908322);
                if (findItem5 != null) {
                    bvb bvbVar3 = (bvb) this.c;
                    if (bvbVar3 instanceof xp9) {
                        try {
                            avb avbVar = bvbVar3.C;
                            if (avbVar != null) {
                                context = avbVar.getContext();
                            } else {
                                context = a.b;
                            }
                        } catch (Exception unused) {
                        }
                        if (context != null && (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) != null) {
                            if (clipboardManager.hasPrimaryClip()) {
                                z = true;
                                findItem5.setVisible(z);
                            }
                        }
                    }
                    z = false;
                    findItem5.setVisible(z);
                }
                bvb bvbVar4 = (bvb) this.c;
                if (bvbVar4.k0 != null && bvbVar4.q() != null) {
                    z0f.b(((bvb) this.c).q().toString(), new nub(this, menu), new nub(this, menu), false);
                } else {
                    this.b = null;
                    b(menu);
                }
                return true;
        }
    }

    public gw3(jw3 jw3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = jw3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
