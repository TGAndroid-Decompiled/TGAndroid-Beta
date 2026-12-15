package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.ui.o;
public final class sw3 implements ActionMode.Callback {
    public final byte a;
    public Object b;
    public final Object c;

    public sw3(kwb kwbVar) {
        this.a = (byte) 1;
        this.c = kwbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        fi6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((kwb) this.c).k0 != null && ((String) this.b) != null && !vm9.d0().contains((String) this.b)) {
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
                if (((vw3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                kwb kwbVar = (kwb) obj;
                vtb vtbVar = kwbVar.m0;
                if (kwbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (kwbVar.w() && kwbVar.a()) {
                            if (!kwbVar.B()) {
                                CharSequence q = kwbVar.q();
                                if (q != null) {
                                    bm.g(q);
                                }
                            }
                            kwbVar.t();
                            kwbVar.e(true);
                            bbf bbfVar = kwbVar.D;
                            if (bbfVar != null) {
                                bbfVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!kwbVar.I() && (r = kwbVar.r(kwbVar.W, false)) != null) {
                            kwbVar.u = 0;
                            kwbVar.v = r.length();
                            kwbVar.t();
                            kwbVar.v();
                            bm.r(vtbVar);
                            bm.f3(vtbVar);
                        }
                    } else if (itemId == 3) {
                        if (kwbVar.k0 != null) {
                            String language = fi6.D0().y.getLanguage();
                            wt wtVar = kwbVar.k0;
                            CharSequence q2 = kwbVar.q();
                            vtb vtbVar2 = new vtb(this, (byte) 4);
                            o oVar = wtVar.a;
                            qdc.M0(oVar.M, oVar.N, (String) this.b, language, q2, null, vtbVar2);
                        }
                        kwbVar.t();
                    } else if (itemId == 2131296504) {
                        if (kwbVar.w()) {
                            fwb fwbVar = kwbVar.W;
                            if (fwbVar instanceof yd2) {
                                xa7Var = ((yd2) fwbVar).getMessageObject();
                            } else {
                                xa7Var = null;
                            }
                            if (xa7Var != null && kwbVar.q() != null) {
                                kwbVar.H(kwbVar.u, kwbVar.v, xa7Var);
                                kwbVar.e(true);
                            }
                        }
                        kwbVar.t();
                    } else if (itemId == 16908320) {
                        kwbVar.C();
                        kwbVar.t();
                    } else if (itemId == 16908322) {
                        kwbVar.G();
                        kwbVar.t();
                    } else {
                        kwbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((vw3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, 16908321, 0, 17039361);
                menu.add(0, 2131296504, 1, fi6.M0(2131746082, null));
                menu.add(0, 3, 2, fi6.M0(2131743514, null));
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
                ((vw3) this.c).F();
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
        kwb kwbVar;
        fwb fwbVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(2131296504);
                if (findItem != null) {
                    findItem.setVisible(((kwb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(16908321);
                if (findItem2 != null) {
                    findItem2.setVisible(((kwb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(16908319);
                if (findItem3 != null && (fwbVar = (kwbVar = (kwb) this.c).W) != null) {
                    CharSequence r = kwbVar.r(fwbVar, false);
                    if (!((kwb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((kwb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        kwb kwbVar2 = (kwb) this.c;
                        if (!kwbVar2.Z && (kwbVar2.u > 0 || kwbVar2.v < r.length() - 1)) {
                            findItem3.setVisible(true);
                        } else {
                            findItem3.setVisible(false);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(16908320);
                if (findItem4 != null) {
                    findItem4.setVisible(((kwb) this.c) instanceof uq9);
                }
                MenuItem findItem5 = menu.findItem(16908322);
                if (findItem5 != null) {
                    kwb kwbVar3 = (kwb) this.c;
                    if (kwbVar3 instanceof uq9) {
                        try {
                            jwb jwbVar = kwbVar3.C;
                            if (jwbVar != null) {
                                context = jwbVar.getContext();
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
                kwb kwbVar4 = (kwb) this.c;
                if (kwbVar4.k0 != null && kwbVar4.q() != null) {
                    q2f.b(((kwb) this.c).q().toString(), new wvb(this, menu), new wvb(this, menu), false);
                } else {
                    this.b = null;
                    b(menu);
                }
                return true;
        }
    }

    public sw3(vw3 vw3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = vw3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
