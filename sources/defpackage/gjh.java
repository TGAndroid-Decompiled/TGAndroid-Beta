package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class gjh extends cih {
    public final transient xkg s;
    public final transient Object[] w;
    public final transient int x;

    public gjh(xkg xkgVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = xkgVar;
        this.w = objArr;
        this.x = i;
    }

    public final ghh A() {
        return new ajh(this);
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.s.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        ghh ghhVar = this.n;
        if (ghhVar == null) {
            ghhVar = A();
            this.n = ghhVar;
        }
        return ghhVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        ghh ghhVar = this.n;
        if (ghhVar == null) {
            ghhVar = A();
            this.n = ghhVar;
        }
        return ghhVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
