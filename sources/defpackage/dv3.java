package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.ui.o;
public final class dv3 implements ActionMode.Callback {
    public final byte a;
    public Object b;
    public final Object c;

    public dv3(opb opbVar) {
        this.a = (byte) 1;
        this.c = opbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        nd6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((opb) this.c).k0 != null && ((String) this.b) != null && !yg9.c0().contains((String) this.b)) {
            z = true;
        } else {
            z = false;
        }
        findItem.setVisible(z);
    }

    @Override
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        s67 s67Var;
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((gv3) obj).H(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                opb opbVar = (opb) obj;
                bab babVar = opbVar.m0;
                if (opbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (opbVar.w() && opbVar.a()) {
                            if (!opbVar.B()) {
                                CharSequence q = opbVar.q();
                                if (q != null) {
                                    hm.g(q);
                                }
                            }
                            opbVar.t();
                            opbVar.e(true);
                            l3f l3fVar = opbVar.D;
                            if (l3fVar != null) {
                                l3fVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!opbVar.I() && (r = opbVar.r(opbVar.W, false)) != null) {
                            opbVar.u = 0;
                            opbVar.v = r.length();
                            opbVar.t();
                            opbVar.v();
                            hm.r(babVar);
                            hm.c3(babVar);
                        }
                    } else if (itemId == 3) {
                        if (opbVar.k0 != null) {
                            String language = nd6.D0().y.getLanguage();
                            xt xtVar = opbVar.k0;
                            CharSequence q2 = opbVar.q();
                            bab babVar2 = new bab(this, (byte) 20);
                            o oVar = xtVar.a;
                            s6c.R0(oVar.M, oVar.N, (String) this.b, language, q2, null, babVar2);
                        }
                        opbVar.t();
                    } else if (itemId == 2131296504) {
                        if (opbVar.w()) {
                            jpb jpbVar = opbVar.W;
                            if (jpbVar instanceof bd2) {
                                s67Var = ((bd2) jpbVar).getMessageObject();
                            } else {
                                s67Var = null;
                            }
                            if (s67Var != null && opbVar.q() != null) {
                                opbVar.H(opbVar.u, opbVar.v, s67Var);
                                opbVar.e(true);
                            }
                        }
                        opbVar.t();
                    } else if (itemId == 16908320) {
                        opbVar.C();
                        opbVar.t();
                    } else if (itemId == 16908322) {
                        opbVar.G();
                        opbVar.t();
                    } else {
                        opbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((gv3) this.c).F();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, 16908321, 0, 17039361);
                menu.add(0, 2131296504, 1, nd6.M0(2131746135, null));
                menu.add(0, 3, 2, nd6.M0(2131743579, null));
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
                ((gv3) this.c).E();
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
        opb opbVar;
        jpb jpbVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(2131296504);
                if (findItem != null) {
                    findItem.setVisible(((opb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(16908321);
                if (findItem2 != null) {
                    findItem2.setVisible(((opb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(16908319);
                if (findItem3 != null && (jpbVar = (opbVar = (opb) this.c).W) != null) {
                    CharSequence r = opbVar.r(jpbVar, false);
                    if (!((opb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((opb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        opb opbVar2 = (opb) this.c;
                        if (!opbVar2.Z && (opbVar2.u > 0 || opbVar2.v < r.length() - 1)) {
                            findItem3.setVisible(true);
                        } else {
                            findItem3.setVisible(false);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(16908320);
                if (findItem4 != null) {
                    findItem4.setVisible(((opb) this.c) instanceof vk9);
                }
                MenuItem findItem5 = menu.findItem(16908322);
                if (findItem5 != null) {
                    opb opbVar3 = (opb) this.c;
                    if (opbVar3 instanceof vk9) {
                        try {
                            npb npbVar = opbVar3.C;
                            if (npbVar != null) {
                                context = npbVar.getContext();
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
                opb opbVar4 = (opb) this.c;
                if (opbVar4.k0 != null && opbVar4.q() != null) {
                    jue.b(((opb) this.c).q().toString(), new apb(this, menu), new apb(this, menu), false);
                } else {
                    this.b = null;
                    b(menu);
                }
                return true;
        }
    }

    public dv3(gv3 gv3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = gv3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
