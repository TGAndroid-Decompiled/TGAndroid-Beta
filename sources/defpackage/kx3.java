package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.ui.l;
public final class kx3 implements ActionMode.Callback {
    public final byte a;
    public Object b;
    public final Object c;

    public kx3(ohe oheVar) {
        this.a = (byte) 1;
        this.c = oheVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        ki6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((ohe) this.c).k0 != null && ((String) this.b) != null && !gm9.k0().contains((String) this.b)) {
            z = true;
        } else {
            z = false;
        }
        findItem.setVisible(z);
    }

    @Override
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        xa7 xa7Var;
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((nx3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                ohe oheVar = (ohe) obj;
                ghb ghbVar = oheVar.m0;
                if (oheVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (oheVar.w() && oheVar.a()) {
                            if (!oheVar.B()) {
                                CharSequence q = oheVar.q();
                                if (q != null) {
                                    nm.g(q);
                                }
                            }
                            oheVar.t();
                            oheVar.e(true);
                            d0i d0iVar = oheVar.D;
                            if (d0iVar != null) {
                                d0iVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!oheVar.I() && (r = oheVar.r(oheVar.W, false)) != null) {
                            oheVar.u = 0;
                            oheVar.v = r.length();
                            oheVar.t();
                            oheVar.v();
                            nm.r(ghbVar);
                            nm.h3(ghbVar);
                        }
                    } else if (itemId == 3) {
                        if (oheVar.k0 != null) {
                            String language = ki6.D0().y.getLanguage();
                            iu iuVar = oheVar.k0;
                            CharSequence q2 = oheVar.q();
                            ghb ghbVar2 = new ghb(this, (byte) 16);
                            l lVar = iuVar.a;
                            yye.N0(lVar.P, lVar.Q, (String) this.b, language, q2, null, ghbVar2);
                        }
                        oheVar.t();
                    } else if (itemId == 2131296504) {
                        if (oheVar.w()) {
                            jhe jheVar = oheVar.W;
                            if (jheVar instanceof od2) {
                                xa7Var = ((od2) jheVar).getMessageObject();
                            } else {
                                xa7Var = null;
                            }
                            if (xa7Var != null && oheVar.q() != null) {
                                oheVar.H(oheVar.u, oheVar.v, xa7Var);
                                oheVar.e(true);
                            }
                        }
                        oheVar.t();
                    } else if (itemId == 16908320) {
                        oheVar.C();
                        oheVar.t();
                    } else if (itemId == 16908322) {
                        oheVar.G();
                        oheVar.t();
                    } else {
                        oheVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((nx3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, 16908321, 0, 17039361);
                menu.add(0, 2131296504, 1, ki6.M0(2131746004, null));
                menu.add(0, 3, 2, ki6.M0(2131743405, null));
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
                ((nx3) this.c).F();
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
        ohe oheVar;
        jhe jheVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(2131296504);
                if (findItem != null) {
                    findItem.setVisible(((ohe) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(16908321);
                if (findItem2 != null) {
                    findItem2.setVisible(((ohe) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(16908319);
                if (findItem3 != null && (jheVar = (oheVar = (ohe) this.c).W) != null) {
                    CharSequence r = oheVar.r(jheVar, false);
                    if (!((ohe) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((ohe) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        ohe oheVar2 = (ohe) this.c;
                        if (!oheVar2.Z && (oheVar2.u > 0 || oheVar2.v < r.length() - 1)) {
                            findItem3.setVisible(true);
                        } else {
                            findItem3.setVisible(false);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(16908320);
                if (findItem4 != null) {
                    findItem4.setVisible(((ohe) this.c) instanceof aq9);
                }
                MenuItem findItem5 = menu.findItem(16908322);
                if (findItem5 != null) {
                    ohe oheVar3 = (ohe) this.c;
                    if (oheVar3 instanceof aq9) {
                        try {
                            nhe nheVar = oheVar3.C;
                            if (nheVar != null) {
                                context = nheVar.getContext();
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
                ohe oheVar4 = (ohe) this.c;
                if (oheVar4.k0 != null && oheVar4.q() != null) {
                    eqh.b(((ohe) this.c).q().toString(), new ahe(this, menu), new ahe(this, menu), false);
                } else {
                    this.b = null;
                    b(menu);
                }
                return true;
        }
    }

    public kx3(nx3 nx3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = nx3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
